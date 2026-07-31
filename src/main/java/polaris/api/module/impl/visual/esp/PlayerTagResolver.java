package polaris.api.module.impl.visual.esp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.PlayerListEntry;
import polaris.api.module.impl.visual.esp.EspColors;
import polaris.api.module.impl.visual.esp.PlayerTag;
import polaris.api.module.impl.visual.esp.TagPart;
import polaris.api.module.impl.visual.esp.TagParts;
import polaris.utils.network.Network;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.repository.friend.FriendUtils;

public final class PlayerTagResolver {
    PlayerTag resolve(PlayerEntity player, MinecraftClient mc) {
        Team team = this.resolvePlayerTeam(player);
        PlayerListEntry playerInfo = this.resolvePlayerInfo(player, mc);
        if (Network.isReallyWorld()) {
            PlayerTag tag = this.resolveReallyWorldPlayerTag(player, team, playerInfo);
            return this.stripDuplicateVoiceStatus(tag);
        }
        PlayerTag tag = this.resolveStyledPlayerTag(player, playerInfo, team);
        return this.stripVoiceStatus(tag);
    }

    private PlayerTag resolveReallyWorldPlayerTag(PlayerEntity player, Team team, PlayerListEntry playerInfo) {
        String donation = this.decodeReallyWorldTag(team == null ? null : team.getPrefix().getString(), true);
        String suffix = this.decodeReallyWorldTag(team == null ? null : team.getSuffix().getString(), true);
        String name = this.decodeReallyWorldTag(player.getName().getString(), false);
        if (name.isBlank()) {
            name = this.decodeReallyWorldTag(player.getNameForScoreboard(), false);
        }
        if (name.isBlank()) {
            name = "Player";
        }
        return new PlayerTag(this.resolveVoiceStatusParts(player, playerInfo), TagParts.list(FontType.BOLD, donation, EspColors.TAG_MUTED), Collections.emptyList(), TagParts.list(FontType.SEMIBOLD, name, EspColors.TAG_TEXT), TagParts.list(FontType.SEMIBOLD, suffix, EspColors.TAG_MUTED));
    }

    private PlayerListEntry resolvePlayerInfo(PlayerEntity player, MinecraftClient mc) {
        if (player == null || mc.getNetworkHandler() == null) {
            return null;
        }
        return mc.getNetworkHandler().getPlayerListEntry(player.getUuid());
    }

    private PlayerTag resolveStyledPlayerTag(PlayerEntity player, PlayerListEntry playerInfo, Team team) {
        Text tabName = playerInfo == null ? null : playerInfo.getDisplayName();
        PlayerTag tabTag = this.resolvePlayerTagFromDisplay(player, playerInfo, tabName);
        if (tabTag != null) {
            return tabTag;
        }
        Text displayName = player == null ? null : player.getDisplayName();
        PlayerTag displayTag = this.resolvePlayerTagFromDisplay(player, playerInfo, displayName);
        if (displayTag != null) {
            return displayTag;
        }
        MutableText teamName = team == null ? null : Team.decorateName((AbstractTeam)team, (Text)Text.literal((String)player.getNameForScoreboard()));
        PlayerTag teamTag = this.resolvePlayerTagFromDisplay(player, playerInfo, (Text)teamName);
        if (teamTag != null) {
            return teamTag;
        }
        VoiceDonationPrefix prefix = this.splitVoiceDonationPrefix(this.componentToTagParts(team == null ? null : team.getPrefix(), FontType.BOLD, EspColors.TAG_MUTED));
        List<TagPart> suffix = this.componentToTagParts(team == null ? null : team.getSuffix(), FontType.SEMIBOLD, EspColors.TAG_MUTED);
        return new PlayerTag(this.resolveVoiceStatusParts(player, playerInfo), TagParts.retagFont(TagParts.stripOuterDecorators(prefix.donation()), FontType.BOLD), TagParts.retagFont(prefix.prefix(), FontType.SEMIBOLD), TagParts.list(FontType.SEMIBOLD, this.resolvePlainPlayerName(player, playerInfo), EspColors.TAG_TEXT), TagParts.retagFont(TagParts.trim(suffix), FontType.SEMIBOLD));
    }

    private PlayerTag resolvePlayerTagFromDisplay(PlayerEntity player, PlayerListEntry playerInfo, Text displayName) {
        List<TagPart> displayParts = TagParts.trim(this.componentToTagParts(displayName, FontType.SEMIBOLD, EspColors.TAG_TEXT));
        if (displayParts.isEmpty()) {
            return null;
        }
        String plain = TagParts.plainText(displayParts);
        NameRange nameRange = this.findNameRange(plain, this.playerNameCandidates(player, playerInfo));
        if (nameRange == null) {
            return null;
        }
        VoiceDonationPrefix prefix = this.splitVoiceDonationPrefix(TagParts.slice(displayParts, 0, nameRange.start()));
        List<TagPart> name = TagParts.trim(TagParts.slice(displayParts, nameRange.start(), nameRange.end()));
        List<TagPart> suffix = TagParts.trim(TagParts.slice(displayParts, nameRange.end(), TagParts.textLength(displayParts)));
        if (name.isEmpty()) {
            name = TagParts.list(FontType.SEMIBOLD, this.resolvePlainPlayerName(player, playerInfo), EspColors.TAG_TEXT);
        }
        return new PlayerTag(prefix.voice(), TagParts.retagFont(TagParts.stripOuterDecorators(prefix.donation()), FontType.BOLD), TagParts.retagFont(prefix.prefix(), FontType.SEMIBOLD), TagParts.retagFont(name, FontType.SEMIBOLD), TagParts.retagFont(suffix, FontType.SEMIBOLD));
    }

    private PlayerTag withFriendPrefix(PlayerEntity player, PlayerTag tag) {
        if (tag == null) {
            tag = new PlayerTag(Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), TagParts.list(FontType.SEMIBOLD, this.resolvePlainPlayerName(player, null), EspColors.TAG_TEXT), Collections.emptyList());
        }
        if (!FriendUtils.isFriend((Entity)player)) {
            return tag;
        }
        return new PlayerTag(tag.voice(), tag.donation(), TagParts.join(TagParts.list(FontType.BOLD, "Friend", EspColors.TAG_MUTED), tag.prefix()), tag.name(), tag.suffix());
    }

    private PlayerTag stripDuplicateVoiceStatus(PlayerTag tag) {
        if (tag == null) {
            return null;
        }
        VoiceStatusSplit donation = this.splitExplicitVoiceStatus(tag.donation());
        VoiceStatusSplit prefix = this.splitExplicitVoiceStatus(tag.prefix());
        VoiceStatusSplit name = this.splitExplicitVoiceStatus(tag.name());
        VoiceStatusSplit suffix = this.splitExplicitVoiceStatus(tag.suffix());
        List<TagPart> voice = tag.voice().isEmpty() ? this.firstVoice(donation.voice(), prefix.voice(), name.voice(), suffix.voice()) : tag.voice();
        return new PlayerTag(voice, donation.remaining(), prefix.remaining(), name.remaining(), suffix.remaining());
    }

    private PlayerTag stripVoiceStatus(PlayerTag tag) {
        if (tag == null) {
            return null;
        }
        return new PlayerTag(Collections.emptyList(), this.splitExplicitVoiceStatus(tag.donation()).remaining(), this.splitExplicitVoiceStatus(tag.prefix()).remaining(), this.splitExplicitVoiceStatus(tag.name()).remaining(), this.splitExplicitVoiceStatus(tag.suffix()).remaining());
    }

    @SafeVarargs
    private final List<TagPart> firstVoice(List<TagPart> ... candidates) {
        for (List<TagPart> candidate : candidates) {
            if (candidate == null || candidate.isEmpty()) continue;
            return candidate;
        }
        return Collections.emptyList();
    }

    private String resolvePlainPlayerName(PlayerEntity player, PlayerListEntry playerInfo) {
        String name;
        String string = name = player == null ? "" : TagParts.clean(player.getName().getString());
        if (name.isBlank() && player != null) {
            name = TagParts.clean(player.getNameForScoreboard());
        }
        if (name.isBlank() && playerInfo != null && playerInfo.getProfile() != null) {
            name = TagParts.clean(playerInfo.getProfile().name());
        }
        return name.isBlank() ? "Player" : name;
    }

    private List<String> playerNameCandidates(PlayerEntity player, PlayerListEntry playerInfo) {
        ArrayList<String> candidates = new ArrayList<String>(3);
        if (player != null) {
            this.addNameCandidate(candidates, TagParts.clean(player.getNameForScoreboard()));
            this.addNameCandidate(candidates, TagParts.clean(player.getName().getString()));
        }
        if (playerInfo != null && playerInfo.getProfile() != null) {
            this.addNameCandidate(candidates, TagParts.clean(playerInfo.getProfile().name()));
        }
        candidates.sort((left, right) -> Integer.compare(right.length(), left.length()));
        return candidates;
    }

    private void addNameCandidate(List<String> candidates, String name) {
        if (name == null || name.isBlank()) {
            return;
        }
        for (String candidate : candidates) {
            if (!candidate.equalsIgnoreCase(name)) continue;
            return;
        }
        candidates.add(name);
    }

    private NameRange findNameRange(String plain, List<String> candidates) {
        if (plain == null || plain.isBlank() || candidates == null || candidates.isEmpty()) {
            return null;
        }
        String lowerPlain = plain.toLowerCase(Locale.ROOT);
        for (String candidate : candidates) {
            String lowerCandidate;
            int index;
            if (candidate == null || candidate.isBlank() || (index = lowerPlain.indexOf(lowerCandidate = candidate.toLowerCase(Locale.ROOT))) < 0) continue;
            return new NameRange(index, index + candidate.length());
        }
        return null;
    }

    private List<TagPart> resolveVoiceStatusParts(PlayerEntity player, PlayerListEntry playerInfo) {
        if (playerInfo == null) {
            return Collections.emptyList();
        }
        List<TagPart> displayParts = TagParts.trim(this.componentToTagParts(playerInfo.getDisplayName(), FontType.SEMIBOLD, EspColors.TAG_MUTED));
        if (displayParts.isEmpty()) {
            return Collections.emptyList();
        }
        String plain = TagParts.plainText(displayParts);
        NameRange nameRange = this.findNameRange(plain, this.playerNameCandidates(player, playerInfo));
        List<TagPart> beforeName = nameRange == null ? displayParts : TagParts.slice(displayParts, 0, nameRange.start());
        return this.splitVoiceStatus(beforeName).voice();
    }

    private VoiceDonationPrefix splitVoiceDonationPrefix(List<TagPart> source) {
        VoiceStatusSplit voice = this.splitVoiceStatus(source);
        DonationPrefix prefix = this.splitDonationPrefix(voice.remaining());
        return new VoiceDonationPrefix(voice.voice(), prefix.donation(), prefix.prefix());
    }

    private VoiceStatusSplit splitVoiceStatus(List<TagPart> source) {
        return this.splitVoiceStatus(source, true);
    }

    private VoiceStatusSplit splitExplicitVoiceStatus(List<TagPart> source) {
        return this.splitVoiceStatus(source, false);
    }

    private VoiceStatusSplit splitVoiceStatus(List<TagPart> source, boolean allowColorFallback) {
        List<TagPart> parts = TagParts.trim(source);
        int index = this.findVoiceStatusIndex(parts, allowColorFallback);
        if (index < 0) {
            return new VoiceStatusSplit(Collections.emptyList(), parts);
        }
        int color = TagParts.colorAt(parts, index, EspColors.TAG_MUTED);
        List<TagPart> voice = List.of(new TagPart(FontType.SEMIBOLD, "\u25cf", color));
        List<TagPart> remaining = TagParts.concat(TagParts.slice(parts, 0, index), TagParts.slice(parts, index + 1, TagParts.textLength(parts)));
        return new VoiceStatusSplit(voice, TagParts.trim(remaining));
    }

    private int findVoiceStatusIndex(List<TagPart> parts, boolean allowColorFallback) {
        String plain = TagParts.plainText(parts);
        for (int i = 0; i < plain.length(); ++i) {
            char c = plain.charAt(i);
            if (Character.isWhitespace(c) || TagParts.isLooseDecorator(c)) continue;
            if (this.getIconLabel(c) != null) {
                return -1;
            }
            if (this.isVoiceStatusGlyph(c)) {
                return i;
            }
            if (allowColorFallback && !Character.isLetterOrDigit(c) && c != '_' && TagParts.colorAt(parts, i, EspColors.TAG_MUTED) != EspColors.TAG_MUTED) {
                return i;
            }
            return -1;
        }
        return -1;
    }

    private boolean isVoiceStatusGlyph(char c) {
        return c == '\u25cf' || c == '\u2022' || c == '\u26ab' || c == '\u25c9' || c == '\u25cb' || c == '\u25a0' || c == '\u25aa' || c == '\u25c6' || c == '\u2666' || c == '\u271a' || c == '+';
    }

    private DonationPrefix splitDonationPrefix(List<TagPart> source) {
        List<TagPart> parts = TagParts.trim(source);
        if (parts.isEmpty()) {
            return new DonationPrefix(Collections.emptyList(), Collections.emptyList());
        }
        List<TagPart> compactParts = TagParts.compactToSingleTextPart(TagParts.stripOuterDecorators(parts), FontType.BOLD, EspColors.TAG_MUTED);
        if (!TagParts.plainText(compactParts).equals(TagParts.plainText(TagParts.stripOuterDecorators(parts)))) {
            return new DonationPrefix(compactParts, Collections.emptyList());
        }
        String plain = TagParts.plainText(parts);
        int donationEnd = this.findDonationEnd(plain);
        if (donationEnd <= 0 || donationEnd >= plain.length()) {
            return new DonationPrefix(compactParts, Collections.emptyList());
        }
        List<TagPart> donation = TagParts.compactToSingleTextPart(TagParts.stripOuterDecorators(TagParts.slice(parts, 0, donationEnd)), FontType.BOLD, EspColors.TAG_MUTED);
        List<TagPart> prefix = TagParts.compactToSingleTextPart(TagParts.stripOuterDecorators(TagParts.trim(TagParts.slice(parts, donationEnd, TagParts.textLength(parts)))), FontType.SEMIBOLD, EspColors.TAG_MUTED);
        return new DonationPrefix(donation, prefix);
    }

    private int findDonationEnd(String plain) {
        char c;
        int end;
        int closingIndex;
        int start;
        if (plain == null || plain.isBlank()) {
            return 0;
        }
        int length = plain.length();
        for (start = 0; start < length && Character.isWhitespace(plain.charAt(start)); ++start) {
        }
        if (start >= length) {
            return 0;
        }
        char first = plain.charAt(start);
        if (TagParts.isOpeningDecorator(first)) {
            int closingIndex2;
            char closing = this.matchingClosingDecorator(first);
            int n = closingIndex2 = closing == '\u0000' ? -1 : plain.indexOf(closing, start + 1);
            if (closingIndex2 >= 0) {
                return closingIndex2 + 1;
            }
        }
        if (first == '\u00ab' && (closingIndex = plain.indexOf(187, start + 1)) >= 0) {
            return closingIndex + 1;
        }
        int letterSpacedEnd = this.findLeadingLetterSpacedDonationEnd(plain, start);
        if (letterSpacedEnd > start) {
            return letterSpacedEnd;
        }
        for (end = start; end < length && !Character.isWhitespace(c = plain.charAt(end)) && c != '|' && c != ':'; ++end) {
        }
        return Math.max(start, end);
    }

    private int findLeadingLetterSpacedDonationEnd(String plain, int start) {
        int index = start;
        int end = start;
        int tokenCount = 0;
        int length = plain.length();
        while (index < length) {
            int spaceStart = index;
            while (index < length && Character.isWhitespace(plain.charAt(index))) {
                ++index;
            }
            if (tokenCount > 0 && index == spaceStart || index >= length) break;
            int tokenStart = index;
            while (index < length && !Character.isWhitespace(plain.charAt(index)) && plain.charAt(index) != '|' && plain.charAt(index) != ':') {
                ++index;
            }
            if (index - tokenStart != 1 || !TagParts.isCompactPrefixChar(plain.charAt(tokenStart))) break;
            ++tokenCount;
            end = index;
        }
        return tokenCount >= 2 ? end : -1;
    }

    private char matchingClosingDecorator(char c) {
        return switch (c) {
            case '[' -> ']';
            case '(' -> ')';
            case '{' -> '}';
            case '<' -> '>';
            default -> '\u0000';
        };
    }

    private List<TagPart> componentToTagParts(Text component, FontType font, int fallbackColor) {
        if (component == null) {
            return Collections.emptyList();
        }
        ArrayList<TagPart> parts = new ArrayList<TagPart>();
        component.visit((style, text) -> {
            this.appendComponentText(parts, font, text, this.colorFromStyle(style, fallbackColor));
            return Optional.empty();
        }, Style.EMPTY);
        if (parts.isEmpty()) {
            this.appendComponentText(parts, font, component.getString(), this.colorFromStyle(component.getStyle(), fallbackColor));
        }
        return TagParts.trim(parts);
    }

    private void appendComponentText(List<TagPart> parts, FontType font, String text, int fallbackColor) {
        if (text == null || text.isEmpty()) {
            return;
        }
        int currentColor = fallbackColor;
        for (int i = 0; i < text.length(); ++i) {
            LegacyFormatResult legacy = this.consumeLegacyFormat(text, i, fallbackColor, currentColor);
            if (legacy != null) {
                currentColor = legacy.color();
                i = legacy.nextIndex();
                continue;
            }
            String token = this.normalizeTagChar(text.charAt(i));
            if (token == null || token.isEmpty()) continue;
            TagParts.appendRaw(parts, font, token, currentColor);
        }
    }

    private LegacyFormatResult consumeLegacyFormat(String text, int index, int fallbackColor, int currentColor) {
        if (text == null || index < 0 || index >= text.length()) {
            return null;
        }
        int current = text.charAt(index);
        if (current == 194 && index + 1 < text.length() && text.charAt(index + 1) == '\u00a7') {
            ++index;
            current = 167;
        }
        if (current != 167 || index + 1 >= text.length()) {
            return null;
        }
        char code = Character.toLowerCase(text.charAt(index + 1));
        if (code == 'x' && index + 13 < text.length()) {
            StringBuilder hex = new StringBuilder(6);
            for (int i = index + 2; i <= index + 12; i += 2) {
                if (text.charAt(i) != '\u00a7') {
                    return new LegacyFormatResult(currentColor, index + 1);
                }
                hex.append(text.charAt(i + 1));
            }
            try {
                return new LegacyFormatResult(0xFF000000 | Integer.parseInt(hex.toString(), 16), index + 13);
            }
            catch (NumberFormatException ignored) {
                return new LegacyFormatResult(currentColor, index + 1);
            }
        }
        if (code == '#' && index + 7 < text.length()) {
            try {
                return new LegacyFormatResult(0xFF000000 | Integer.parseInt(text.substring(index + 2, index + 8), 16), index + 7);
            }
            catch (NumberFormatException ignored) {
                return new LegacyFormatResult(currentColor, index + 1);
            }
        }
        Integer legacyColor = switch (code) {
            case '0' -> -16777216;
            case '1' -> -16777046;
            case '2' -> -16733696;
            case '3' -> -16733526;
            case '4' -> -5636096;
            case '5' -> -5635926;
            case '6' -> -22016;
            case '7' -> -5592406;
            case '8' -> -11184811;
            case '9' -> -11184641;
            case 'a' -> -11141291;
            case 'b' -> -11141121;
            case 'c' -> -43691;
            case 'd' -> -43521;
            case 'e' -> -171;
            case 'f' -> -1;
            case 'r' -> fallbackColor;
            default -> null;
        };
        return new LegacyFormatResult(legacyColor == null ? currentColor : legacyColor, index + 1);
    }

    private String normalizeTagChar(char value) {
        if (value == '\u0000' || Character.isISOControl(value)) {
            return "";
        }
        if (value == '\u00c2' || value == '\u00a0' || value == '\u200b' || value == '\ufeff' || Character.isWhitespace(value)) {
            return " ";
        }
        return String.valueOf(value);
    }

    private int colorFromStyle(Style style, int fallbackColor) {
        if (style != null && style.getColor() != null) {
            return 0xFF000000 | style.getColor().getRgb();
        }
        return fallbackColor;
    }

    private Team resolvePlayerTeam(PlayerEntity player) {
        if (player == null || player.getEntityWorld() == null) {
            return null;
        }
        Scoreboard scoreboard = player.getEntityWorld().getScoreboard();
        Team team = scoreboard.getScoreHolderTeam(player.getNameForScoreboard());
        if (team == null) {
            team = scoreboard.getScoreHolderTeam(player.getName().getString());
        }
        return team;
    }

    private String decodeReallyWorldTag(String text, boolean stripDecorators) {
        if (text == null || text.isBlank()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(text.length());
        boolean skipFormatting = false;
        boolean pendingSpace = false;
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (skipFormatting) {
                skipFormatting = false;
                continue;
            }
            if (c == '\u00a7') {
                skipFormatting = true;
                continue;
            }
            if (c == '\u00c2' || c == '\u00a0' || c == '\u200b' || c == '\ufeff' || Character.isWhitespace(c)) {
                pendingSpace = builder.length() > 0;
                continue;
            }
            String token = this.getIconLabel(c);
            if (token == null) {
                token = this.normalizeReallyWorldChar(c);
            }
            if (token == null || token.isBlank()) continue;
            if (pendingSpace && builder.length() > 0 && !this.startsWithDecorator(token)) {
                builder.append(' ');
            }
            builder.append(token);
            pendingSpace = false;
        }
        String result = TagParts.clean(builder.toString());
        return stripDecorators ? this.stripTagDecorators(result) : result;
    }

    private boolean startsWithDecorator(String token) {
        if (token.isEmpty()) {
            return false;
        }
        char c = token.charAt(0);
        return c == ']' || c == ')' || c == '}' || c == '>' || c == ':' || c == '|';
    }

    private String stripTagDecorators(String text) {
        boolean changed;
        if (text == null || text.isBlank()) {
            return "";
        }
        String result = text.trim();
        do {
            changed = false;
            if (result.length() >= 2 && TagParts.isOpeningDecorator(result.charAt(0)) && TagParts.isClosingDecorator(result.charAt(result.length() - 1))) {
                result = result.substring(1, result.length() - 1).trim();
                changed = true;
            }
            while (!result.isEmpty() && TagParts.isLooseDecorator(result.charAt(0))) {
                result = result.substring(1).trim();
                changed = true;
            }
            while (!result.isEmpty() && TagParts.isLooseDecorator(result.charAt(result.length() - 1))) {
                result = result.substring(0, result.length() - 1).trim();
                changed = true;
            }
        } while (changed);
        return result;
    }

    private String normalizeReallyWorldChar(char value) {
        if (Character.isISOControl(value)) {
            return "";
        }
        return switch (value) {
            case '\u0262' -> "G";
            case '\u029c' -> "H";
            case '\u026a' -> "I";
            case '\u0274' -> "N";
            case '\u0280' -> "R";
            case '\u028f' -> "Y";
            case '\u1d05' -> "D";
            case '\u1d07' -> "E";
            case '\u1d0a' -> "J";
            case '\u1d0b' -> "K";
            case '\u1d0d' -> "M";
            case '\u1d0f' -> "O";
            case '\u1d18' -> "P";
            case '\u1d1b' -> "T";
            case '\u1d1c' -> "U";
            case '\u1d20' -> "V";
            case '\u1d21' -> "W";
            case '\u1d00' -> "A";
            case '\u0299' -> "B";
            case '\u1d04' -> "C";
            case '\ua731' -> "S";
            case '\u0493' -> "F";
            case '\u029f' -> "L";
            case '\u01eb' -> "Q";
            default -> String.valueOf(value);
        };
    }

    private String getIconLabel(char c) {
        return switch (c) {
            case '\ua500' -> "PLAYER";
            case '\ua504' -> "HERO";
            case '\ua508' -> "TITAN";
            case '\ua512' -> "AVENGER";
            case '\ua516' -> "OVERLORD";
            case '\ua520' -> "MAGISTER";
            case '\ua524' -> "IMPERATOR";
            case '\ua528' -> "DRAGON";
            case '\ua532' -> "BULL";
            case '\ua552' -> "RABBIT";
            case '\ua536' -> "TIGER";
            case '\ua544' -> "DRACULA";
            case '\ua556' -> "BUNNY";
            case '\ua540' -> "HYDRA";
            case '\ua548' -> "COBRA";
            case '\ua501' -> "MEDIA";
            case '\ua505' -> "YT";
            case '\ua560' -> "D.HELPER";
            case '\ua509' -> "HELPER";
            case '\ua513' -> "ML.MODER";
            case '\ua517' -> "MODER";
            case '\ua521' -> "MODER+";
            case '\ua525' -> "ST.MODER";
            case '\ua529' -> "GL.MODER";
            case '\ua533' -> "ML.ADMIN";
            case '\ua537' -> "ADMIN";
            case '\ua545' -> "VAMPIRE";
            case '\ua549' -> "PEGAS";
            default -> null;
        };
    }

    private record VoiceDonationPrefix(List<TagPart> voice, List<TagPart> donation, List<TagPart> prefix) {
    }

    private record NameRange(int start, int end) {
    }

    private record VoiceStatusSplit(List<TagPart> voice, List<TagPart> remaining) {
    }

    private record DonationPrefix(List<TagPart> donation, List<TagPart> prefix) {
    }

    private record LegacyFormatResult(int color, int nextIndex) {
    }
}

