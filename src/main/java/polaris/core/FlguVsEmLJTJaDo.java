package polaris.core;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.PlayerListEntry;

@SRt3sbY
@esYAbDw
@VaQXV
public final class FlguVsEmLJTJaDo {
   public gvpXZQ2w7RPnI AbavEhm(List<q682VXU8lImpKOsoCc> var1) {
      FeivTQHnWcmj33K1Pq var2 = this.HLeYXpVS0M(var1);
      E2BT5CmOJpo var3 = this.WymuSIjL(var2.remaining());
      return new gvpXZQ2w7RPnI(var2.voice(), var3.donation(), var3.prefix());
   }

   public String OYbYnQw(char var1) {
      if (Character.isISOControl(var1)) {
         return "";
      }

      return switch (var1) {
         case 'ǫ' -> "Q";
         case 'ɢ' -> "G";
         case 'ɪ' -> "I";
         case 'ɴ' -> "N";
         case 'ʀ' -> "R";
         case 'ʏ' -> "Y";
         case 'ʙ' -> "B";
         case 'ʜ' -> "H";
         case 'ʟ' -> "L";
         case 'ғ' -> "F";
         case 'ᴀ' -> "A";
         case 'ᴄ' -> "C";
         case 'ᴅ' -> "D";
         case 'ᴇ' -> "E";
         case 'ᴊ' -> "J";
         case 'ᴋ' -> "K";
         case 'ᴍ' -> "M";
         case 'ᴏ' -> "O";
         case 'ᴘ' -> "P";
         case 'ᴛ' -> "T";
         case 'ᴜ' -> "U";
         case 'ᴠ' -> "V";
         case 'ᴡ' -> "W";
         case 'ꜱ' -> "S";
         default -> String.valueOf(var1);
      };
   }

   public int ei9wSnuipgp(String var1) {
      if (var1 != null && !var1.isBlank()) {
         int var2 = 0;
         int var3 = var1.length();

         while (var2 < var3 && Character.isWhitespace(var1.charAt(var2))) {
            var2++;
         }

         if (var2 >= var3) {
            return 0;
         }

         char var4 = var1.charAt(var2);
         if (dpYHSheB4i1Dyvx.isOpeningDecorator(var4)) {
            char var5 = this.Ne5g4E(var4);
            int var6 = var5 == 0 ? -1 : var1.indexOf(var5, var2 + 1);
            if (var6 >= 0) {
               return var6 + 1;
            }
         }

         if (var4 == 171) {
            int var8 = var1.indexOf(187, var2 + 1);
            if (var8 >= 0) {
               return var8 + 1;
            }
         }

         int var9 = this.VRRdgYY(var1, var2);
         if (var9 > var2) {
            return var9;
         }

         int var10;
         for (var10 = var2; var10 < var3; var10++) {
            char var7 = var1.charAt(var10);
            if (Character.isWhitespace(var7) || var7 == '|' || var7 == ':') {
               break;
            }
         }

         return Math.max(var2, var10);
      } else {
         return 0;
      }
   }

   public List<q682VXU8lImpKOsoCc> kGhZlzdMFQ(Text var1, FontFamily var2, int var3) {
      if (var1 == null) {
         return Collections.emptyList();
      }

      ArrayList var4 = new ArrayList();
      var1.visit((var4x, var5) -> {
         this.kcyJSXHaWeV(var4, var2, var5, this.jmj6TzmFJr3(var4x, var3));
         return Optional.empty();
      }, Style.EMPTY);
      if (var4.isEmpty()) {
         this.kcyJSXHaWeV(var4, var2, var1.getString(), this.jmj6TzmFJr3(var1.getStyle(), var3));
      }

      return dpYHSheB4i1Dyvx.trim(var4);
   }

   public int jmj6TzmFJr3(Style var1, int var2) {
      return var1 != null && var1.getColor() != null ? 0xFF000000 | var1.getColor().getRgb() : var2;
   }

   public G3LxaITngOU8n qDbxIQ(PlayerEntity var1, PlayerListEntry var2, Text var3) {
      List var4 = dpYHSheB4i1Dyvx.trim(this.kGhZlzdMFQ(var3, FontFamily.SEMIBOLD, oaWHJ5Iwyvk46b.TAG_TEXT));
      if (var4.isEmpty()) {
         return null;
      }

      String var5 = dpYHSheB4i1Dyvx.plainText(var4);
      k9SnlVZCXVt var6 = this.ykIuiqduPSP(var5, this.Q6MrGnJf5Jpb(var1, var2));
      if (var6 == null) {
         return null;
      }

      gvpXZQ2w7RPnI var7 = this.AbavEhm(dpYHSheB4i1Dyvx.slice(var4, 0, var6.start()));
      List var8 = dpYHSheB4i1Dyvx.trim(dpYHSheB4i1Dyvx.slice(var4, var6.start(), var6.end()));
      List var9 = dpYHSheB4i1Dyvx.trim(dpYHSheB4i1Dyvx.slice(var4, var6.end(), dpYHSheB4i1Dyvx.textLength(var4)));
      if (var8.isEmpty()) {
         var8 = dpYHSheB4i1Dyvx.list(FontFamily.SEMIBOLD, this.nwSDAGdVgQ5(var1, var2), oaWHJ5Iwyvk46b.TAG_TEXT);
      }

      return new G3LxaITngOU8n(
         var7.voice(),
         dpYHSheB4i1Dyvx.retagFont(dpYHSheB4i1Dyvx.stripOuterDecorators(var7.donation()), FontFamily.BOLD),
         dpYHSheB4i1Dyvx.retagFont(var7.prefix(), FontFamily.SEMIBOLD),
         dpYHSheB4i1Dyvx.retagFont(var8, FontFamily.SEMIBOLD),
         dpYHSheB4i1Dyvx.retagFont(var9, FontFamily.SEMIBOLD)
      );
   }

   public G3LxaITngOU8n yJblC5L(PlayerEntity var1, PlayerListEntry var2, Team var3) {
      Text var4 = var2 == null ? null : var2.getDisplayName();
      G3LxaITngOU8n var5 = this.qDbxIQ(var1, var2, var4);
      if (var5 != null) {
         return var5;
      }

      Text var6 = var1 == null ? null : var1.getDisplayName();
      G3LxaITngOU8n var7 = this.qDbxIQ(var1, var2, var6);
      if (var7 != null) {
         return var7;
      }

      MutableText var8 = var3 == null ? null : Team.decorateName(var3, Text.literal(var1.getNameForScoreboard()));
      G3LxaITngOU8n var9 = this.qDbxIQ(var1, var2, var8);
      if (var9 != null) {
         return var9;
      }

      gvpXZQ2w7RPnI var10 = this.AbavEhm(this.kGhZlzdMFQ(var3 == null ? null : var3.getPrefix(), FontFamily.BOLD, oaWHJ5Iwyvk46b.TAG_MUTED));
      List var11 = this.kGhZlzdMFQ(var3 == null ? null : var3.getSuffix(), FontFamily.SEMIBOLD, oaWHJ5Iwyvk46b.TAG_MUTED);
      return new G3LxaITngOU8n(
         this.QmRhu3(var1, var2),
         dpYHSheB4i1Dyvx.retagFont(dpYHSheB4i1Dyvx.stripOuterDecorators(var10.donation()), FontFamily.BOLD),
         dpYHSheB4i1Dyvx.retagFont(var10.prefix(), FontFamily.SEMIBOLD),
         dpYHSheB4i1Dyvx.list(FontFamily.SEMIBOLD, this.nwSDAGdVgQ5(var1, var2), oaWHJ5Iwyvk46b.TAG_TEXT),
         dpYHSheB4i1Dyvx.retagFont(dpYHSheB4i1Dyvx.trim(var11), FontFamily.SEMIBOLD)
      );
   }

   public String L4przIXg(char var1) {
      if (var1 == 0 || Character.isISOControl(var1)) {
         return "";
      } else {
         return var1 != 194 && var1 != 160 && var1 != 8203 && var1 != '\ufeff' && !Character.isWhitespace(var1) ? String.valueOf(var1) : " ";
      }
   }

   public void kcyJSXHaWeV(List<q682VXU8lImpKOsoCc> var1, FontFamily var2, String var3, int var4) {
      if (var3 != null && !var3.isEmpty()) {
         int var5 = var4;

         for (int var6 = 0; var6 < var3.length(); var6++) {
            nJoKUVIbBCusFB var7 = this.w2STQiaHSxyu(var3, var6, var4, var5);
            if (var7 != null) {
               var5 = var7.color();
               var6 = var7.nextIndex();
            } else {
               String var8 = this.L4przIXg(var3.charAt(var6));
               if (var8 != null && !var8.isEmpty()) {
                  dpYHSheB4i1Dyvx.appendRaw(var1, var2, var8, var5);
               }
            }
         }
      }
   }

   public FeivTQHnWcmj33K1Pq V4VCUCZ(List<q682VXU8lImpKOsoCc> var1, boolean var2) {
      List var3 = dpYHSheB4i1Dyvx.trim(var1);
      int var4 = this.uKwqWE(var3, var2);
      if (var4 < 0) {
         return new FeivTQHnWcmj33K1Pq(Collections.emptyList(), var3);
      }

      int var5 = dpYHSheB4i1Dyvx.colorAt(var3, var4, oaWHJ5Iwyvk46b.TAG_MUTED);
      List var6 = List.of(new q682VXU8lImpKOsoCc(FontFamily.SEMIBOLD, "●", var5));
      List var7 = dpYHSheB4i1Dyvx.concat(dpYHSheB4i1Dyvx.slice(var3, 0, var4), dpYHSheB4i1Dyvx.slice(var3, var4 + 1, dpYHSheB4i1Dyvx.textLength(var3)));
      return new FeivTQHnWcmj33K1Pq(var6, dpYHSheB4i1Dyvx.trim(var7));
   }

   public G3LxaITngOU8n jAtpkGHi8Uvb(PlayerEntity var1, Team var2, PlayerListEntry var3) {
      String var4 = this.tCPfI7wGwY7(var2 == null ? null : var2.getPrefix().getString(), true);
      String var5 = this.tCPfI7wGwY7(var2 == null ? null : var2.getSuffix().getString(), true);
      String var6 = this.tCPfI7wGwY7(var1.getName().getString(), false);
      if (var6.isBlank()) {
         var6 = this.tCPfI7wGwY7(var1.getNameForScoreboard(), false);
      }

      if (var6.isBlank()) {
         var6 = "Player";
      }

      return new G3LxaITngOU8n(
         this.QmRhu3(var1, var3),
         dpYHSheB4i1Dyvx.list(FontFamily.BOLD, var4, oaWHJ5Iwyvk46b.TAG_MUTED),
         Collections.emptyList(),
         dpYHSheB4i1Dyvx.list(FontFamily.SEMIBOLD, var6, oaWHJ5Iwyvk46b.TAG_TEXT),
         dpYHSheB4i1Dyvx.list(FontFamily.SEMIBOLD, var5, oaWHJ5Iwyvk46b.TAG_MUTED)
      );
   }

   public G3LxaITngOU8n resolve(PlayerEntity var1, MinecraftClient var2) {
      Team var3 = this.lfAK85dkoI(var1);
      PlayerListEntry var4 = this.ldfALA5(var1, var2);
      if (buxJI5KPIcLGo.isReallyWorld()) {
         G3LxaITngOU8n var6 = this.jAtpkGHi8Uvb(var1, var3, var4);
         return this.KWfS12z(var6);
      } else {
         G3LxaITngOU8n var5 = this.yJblC5L(var1, var4, var3);
         return this.zebu8bXVTf(var5);
      }
   }

   public List<q682VXU8lImpKOsoCc> QmRhu3(PlayerEntity var1, PlayerListEntry var2) {
      if (var2 == null) {
         return Collections.emptyList();
      }

      List var3 = dpYHSheB4i1Dyvx.trim(this.kGhZlzdMFQ(var2.getDisplayName(), FontFamily.SEMIBOLD, oaWHJ5Iwyvk46b.TAG_MUTED));
      if (var3.isEmpty()) {
         return Collections.emptyList();
      }

      String var4 = dpYHSheB4i1Dyvx.plainText(var3);
      k9SnlVZCXVt var5 = this.ykIuiqduPSP(var4, this.Q6MrGnJf5Jpb(var1, var2));
      List var6 = var5 == null ? var3 : dpYHSheB4i1Dyvx.slice(var3, 0, var5.start());
      return this.HLeYXpVS0M(var6).voice();
   }

   public G3LxaITngOU8n zebu8bXVTf(G3LxaITngOU8n var1) {
      return var1 == null
         ? null
         : new G3LxaITngOU8n(
            Collections.emptyList(),
            this.H68H4mFC8hYH(var1.donation()).remaining(),
            this.H68H4mFC8hYH(var1.prefix()).remaining(),
            this.H68H4mFC8hYH(var1.name()).remaining(),
            this.H68H4mFC8hYH(var1.suffix()).remaining()
         );
   }

   public char Ne5g4E(char var1) {
      return switch (var1) {
         case '(' -> ')';
         case '<' -> '>';
         case '[' -> ']';
         case '{' -> '}';
         default -> '\u0000';
      };
   }

   @SafeVarargs
   private final List<q682VXU8lImpKOsoCc> QxT0CI8rC7(List<q682VXU8lImpKOsoCc>... var1) {
      for (List var5 : var1) {
         if (var5 != null && !var5.isEmpty()) {
            return var5;
         }
      }

      return Collections.emptyList();
   }

   public Team lfAK85dkoI(PlayerEntity var1) {
      if (var1 != null && var1.getEntityWorld() != null) {
         Scoreboard var2 = var1.getEntityWorld().getScoreboard();
         Team var3 = var2.getScoreHolderTeam(var1.getNameForScoreboard());
         if (var3 == null) {
            var3 = var2.getScoreHolderTeam(var1.getName().getString());
         }

         return var3;
      } else {
         return null;
      }
   }

   public FeivTQHnWcmj33K1Pq HLeYXpVS0M(List<q682VXU8lImpKOsoCc> var1) {
      return this.V4VCUCZ(var1, true);
   }

   public G3LxaITngOU8n qLJzEzK(PlayerEntity var1, G3LxaITngOU8n var2) {
      if (var2 == null) {
         var2 = new G3LxaITngOU8n(
            Collections.emptyList(),
            Collections.emptyList(),
            Collections.emptyList(),
            dpYHSheB4i1Dyvx.list(FontFamily.SEMIBOLD, this.nwSDAGdVgQ5(var1, null), oaWHJ5Iwyvk46b.TAG_TEXT),
            Collections.emptyList()
         );
      }

      return !XLOymh3OITXWHWZBBe.isFriend(var1)
         ? var2
         : new G3LxaITngOU8n(
            var2.voice(),
            var2.donation(),
            dpYHSheB4i1Dyvx.join(dpYHSheB4i1Dyvx.list(FontFamily.BOLD, "Friend", oaWHJ5Iwyvk46b.TAG_MUTED), var2.prefix()),
            var2.name(),
            var2.suffix()
         );
   }

   public int uKwqWE(List<q682VXU8lImpKOsoCc> var1, boolean var2) {
      String var3 = dpYHSheB4i1Dyvx.plainText(var1);

      for (int var4 = 0; var4 < var3.length(); var4++) {
         char var5 = var3.charAt(var4);
         if (!Character.isWhitespace(var5) && !dpYHSheB4i1Dyvx.isLooseDecorator(var5)) {
            if (this.ZCgOwyn(var5) != null) {
               return -1;
            }

            if (this.dzEBRa8V(var5)) {
               return var4;
            }

            if (var2
               && !Character.isLetterOrDigit(var5)
               && var5 != '_'
               && dpYHSheB4i1Dyvx.colorAt(var1, var4, oaWHJ5Iwyvk46b.TAG_MUTED) != oaWHJ5Iwyvk46b.TAG_MUTED) {
               return var4;
            }

            return -1;
         }
      }

      return -1;
   }

   public E2BT5CmOJpo WymuSIjL(List<q682VXU8lImpKOsoCc> var1) {
      List var2 = dpYHSheB4i1Dyvx.trim(var1);
      if (var2.isEmpty()) {
         return new E2BT5CmOJpo(Collections.emptyList(), Collections.emptyList());
      } else {
         List var3 = dpYHSheB4i1Dyvx.compactToSingleTextPart(dpYHSheB4i1Dyvx.stripOuterDecorators(var2), FontFamily.BOLD, oaWHJ5Iwyvk46b.TAG_MUTED);
         if (!dpYHSheB4i1Dyvx.plainText(var3).equals(dpYHSheB4i1Dyvx.plainText(dpYHSheB4i1Dyvx.stripOuterDecorators(var2)))) {
            return new E2BT5CmOJpo(var3, Collections.emptyList());
         } else {
            String var4 = dpYHSheB4i1Dyvx.plainText(var2);
            int var5 = this.ei9wSnuipgp(var4);
            if (var5 > 0 && var5 < var4.length()) {
               List var6 = dpYHSheB4i1Dyvx.compactToSingleTextPart(
                  dpYHSheB4i1Dyvx.stripOuterDecorators(dpYHSheB4i1Dyvx.slice(var2, 0, var5)), FontFamily.BOLD, oaWHJ5Iwyvk46b.TAG_MUTED
               );
               List var7 = dpYHSheB4i1Dyvx.compactToSingleTextPart(
                  dpYHSheB4i1Dyvx.stripOuterDecorators(dpYHSheB4i1Dyvx.trim(dpYHSheB4i1Dyvx.slice(var2, var5, dpYHSheB4i1Dyvx.textLength(var2)))),
                  FontFamily.SEMIBOLD,
                  oaWHJ5Iwyvk46b.TAG_MUTED
               );
               return new E2BT5CmOJpo(var6, var7);
            } else {
               return new E2BT5CmOJpo(var3, Collections.emptyList());
            }
         }
      }
   }

   public String tCPfI7wGwY7(String var1, boolean var2) {
      if (var1 != null && !var1.isBlank()) {
         StringBuilder var3 = new StringBuilder(var1.length());
         boolean var4 = false;
         boolean var5 = false;

         for (int var6 = 0; var6 < var1.length(); var6++) {
            char var7 = var1.charAt(var6);
            if (var4) {
               var4 = false;
            } else if (var7 == 167) {
               var4 = true;
            } else if (var7 != 194 && var7 != 160 && var7 != 8203 && var7 != '\ufeff' && !Character.isWhitespace(var7)) {
               String var8 = this.ZCgOwyn(var7);
               if (var8 == null) {
                  var8 = this.OYbYnQw(var7);
               }

               if (var8 != null && !var8.isBlank()) {
                  if (var5 && var3.length() > 0 && !this.pyAh9WDFHyf8(var8)) {
                     var3.append(' ');
                  }

                  var3.append(var8);
                  var5 = false;
               }
            } else {
               var5 = var3.length() > 0;
            }
         }

         String var9 = dpYHSheB4i1Dyvx.clean(var3.toString());
         return var2 ? this.PWNPhN2Iv(var9) : var9;
      } else {
         return "";
      }
   }

   public k9SnlVZCXVt ykIuiqduPSP(String var1, List<String> var2) {
      if (var1 != null && !var1.isBlank() && var2 != null && !var2.isEmpty()) {
         String var3 = var1.toLowerCase(Locale.ROOT);

         for (String var5 : var2) {
            if (var5 != null && !var5.isBlank()) {
               String var6 = var5.toLowerCase(Locale.ROOT);
               int var7 = var3.indexOf(var6);
               if (var7 >= 0) {
                  return new k9SnlVZCXVt(var7, var7 + var5.length());
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public PlayerListEntry ldfALA5(PlayerEntity var1, MinecraftClient var2) {
      return var1 != null && var2.getNetworkHandler() != null ? var2.getNetworkHandler().getPlayerListEntry(var1.getUuid()) : null;
   }

   public void ev0yW0nbEJ(List<String> var1, String var2) {
      if (var2 != null && !var2.isBlank()) {
         for (String var4 : var1) {
            if (var4.equalsIgnoreCase(var2)) {
               return;
            }
         }

         var1.add(var2);
      }
   }

   public List<String> Q6MrGnJf5Jpb(PlayerEntity var1, PlayerListEntry var2) {
      ArrayList var3 = new ArrayList(3);
      if (var1 != null) {
         this.ev0yW0nbEJ(var3, dpYHSheB4i1Dyvx.clean(var1.getNameForScoreboard()));
         this.ev0yW0nbEJ(var3, dpYHSheB4i1Dyvx.clean(var1.getName().getString()));
      }

      if (var2 != null && var2.getProfile() != null) {
         this.ev0yW0nbEJ(var3, dpYHSheB4i1Dyvx.clean(var2.getProfile().name()));
      }

      var3.sort((var0, var1x) -> Integer.compare(((String)var1x).length(), ((String)var0).length()));
      return var3;
   }

   public String nwSDAGdVgQ5(PlayerEntity var1, PlayerListEntry var2) {
      String var3 = var1 == null ? "" : dpYHSheB4i1Dyvx.clean(var1.getName().getString());
      if (var3.isBlank() && var1 != null) {
         var3 = dpYHSheB4i1Dyvx.clean(var1.getNameForScoreboard());
      }

      if (var3.isBlank() && var2 != null && var2.getProfile() != null) {
         var3 = dpYHSheB4i1Dyvx.clean(var2.getProfile().name());
      }

      return var3.isBlank() ? "Player" : var3;
   }

   public nJoKUVIbBCusFB w2STQiaHSxyu(String var1, int var2, int var3, int var4) {
      if (var1 != null && var2 >= 0 && var2 < var1.length()) {
         char var5 = var1.charAt(var2);
         if (var5 == 194 && var2 + 1 < var1.length() && var1.charAt(var2 + 1) == 167) {
            var2++;
            var5 = 167;
         }

         if (var5 == 167 && var2 + 1 < var1.length()) {
            char var6 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (var6 == 'x' && var2 + 13 < var1.length()) {
               StringBuilder var11 = new StringBuilder(6);

               for (int var8 = var2 + 2; var8 <= var2 + 12; var8 += 2) {
                  if (var1.charAt(var8) != 167) {
                     return new nJoKUVIbBCusFB(var4, var2 + 1);
                  }

                  var11.append(var1.charAt(var8 + 1));
               }

               try {
                  return new nJoKUVIbBCusFB(0xFF000000 | Integer.parseInt(var11.toString(), 16), var2 + 13);
               } catch (NumberFormatException var9) {
                  return new nJoKUVIbBCusFB(var4, var2 + 1);
               }
            } else if (var6 == '#' && var2 + 7 < var1.length()) {
               try {
                  return new nJoKUVIbBCusFB(0xFF000000 | Integer.parseInt(var1.substring(var2 + 2, var2 + 8), 16), var2 + 7);
               } catch (NumberFormatException var10) {
                  return new nJoKUVIbBCusFB(var4, var2 + 1);
               }
            } else {
               Integer var7 = switch (var6) {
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
                  default -> null;
                  case 'a' -> -11141291;
                  case 'b' -> -11141121;
                  case 'c' -> -43691;
                  case 'd' -> -43521;
                  case 'e' -> -171;
                  case 'f' -> -1;
                  case 'r' -> var3;
               };
               return new nJoKUVIbBCusFB(var7 == null ? var4 : var7, var2 + 1);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean dzEBRa8V(char var1) {
      return var1 == 9679
         || var1 == 8226
         || var1 == 9899
         || var1 == 9673
         || var1 == 9675
         || var1 == 9632
         || var1 == 9642
         || var1 == 9670
         || var1 == 9830
         || var1 == 10010
         || var1 == '+';
   }

   public int VRRdgYY(String var1, int var2) {
      int var3 = var2;
      int var4 = var2;
      int var5 = 0;

      for (int var6 = var1.length(); var3 < var6; var4 = var3) {
         int var7 = var3;

         while (var3 < var6 && Character.isWhitespace(var1.charAt(var3))) {
            var3++;
         }

         if (var5 > 0 && var3 == var7 || var3 >= var6) {
            break;
         }

         int var8 = var3;

         while (var3 < var6 && !Character.isWhitespace(var1.charAt(var3)) && var1.charAt(var3) != '|' && var1.charAt(var3) != ':') {
            var3++;
         }

         if (var3 - var8 != 1 || !dpYHSheB4i1Dyvx.isCompactPrefixChar(var1.charAt(var8))) {
            break;
         }

         var5++;
      }

      return var5 >= 2 ? var4 : -1;
   }

   public String PWNPhN2Iv(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim();

         boolean var3;
         do {
            var3 = false;
            if (var2.length() >= 2 && dpYHSheB4i1Dyvx.isOpeningDecorator(var2.charAt(0)) && dpYHSheB4i1Dyvx.isClosingDecorator(var2.charAt(var2.length() - 1))) {
               var2 = var2.substring(1, var2.length() - 1).trim();
               var3 = true;
            }

            while (!var2.isEmpty() && dpYHSheB4i1Dyvx.isLooseDecorator(var2.charAt(0))) {
               var2 = var2.substring(1).trim();
               var3 = true;
            }

            while (!var2.isEmpty() && dpYHSheB4i1Dyvx.isLooseDecorator(var2.charAt(var2.length() - 1))) {
               var2 = var2.substring(0, var2.length() - 1).trim();
               var3 = true;
            }
         } while (var3);

         return var2;
      } else {
         return "";
      }
   }

   public FeivTQHnWcmj33K1Pq H68H4mFC8hYH(List<q682VXU8lImpKOsoCc> var1) {
      return this.V4VCUCZ(var1, false);
   }

   public G3LxaITngOU8n KWfS12z(G3LxaITngOU8n var1) {
      if (var1 == null) {
         return null;
      }

      FeivTQHnWcmj33K1Pq var2 = this.H68H4mFC8hYH(var1.donation());
      FeivTQHnWcmj33K1Pq var3 = this.H68H4mFC8hYH(var1.prefix());
      FeivTQHnWcmj33K1Pq var4 = this.H68H4mFC8hYH(var1.name());
      FeivTQHnWcmj33K1Pq var5 = this.H68H4mFC8hYH(var1.suffix());
      List var6 = var1.voice().isEmpty() ? this.QxT0CI8rC7(var2.voice(), var3.voice(), var4.voice(), var5.voice()) : var1.voice();
      return new G3LxaITngOU8n(var6, var2.remaining(), var3.remaining(), var4.remaining(), var5.remaining());
   }

   public boolean pyAh9WDFHyf8(String var1) {
      if (var1.isEmpty()) {
         return false;
      }

      char var2 = var1.charAt(0);
      return var2 == ']' || var2 == ')' || var2 == '}' || var2 == '>' || var2 == ':' || var2 == '|';
   }

   public String ZCgOwyn(char var1) {
      return switch (var1) {
         case 'ꔀ' -> "PLAYER";
         case 'ꔁ' -> "MEDIA";
         default -> null;
         case 'ꔄ' -> "HERO";
         case 'ꔅ' -> "YT";
         case 'ꔈ' -> "TITAN";
         case 'ꔉ' -> "HELPER";
         case 'ꔒ' -> "AVENGER";
         case 'ꔓ' -> "ML.MODER";
         case 'ꔖ' -> "OVERLORD";
         case 'ꔗ' -> "MODER";
         case 'ꔠ' -> "MAGISTER";
         case 'ꔡ' -> "MODER+";
         case 'ꔤ' -> "IMPERATOR";
         case 'ꔥ' -> "ST.MODER";
         case 'ꔨ' -> "DRAGON";
         case 'ꔩ' -> "GL.MODER";
         case 'ꔲ' -> "BULL";
         case 'ꔳ' -> "ML.ADMIN";
         case 'ꔶ' -> "TIGER";
         case 'ꔷ' -> "ADMIN";
         case 'ꕀ' -> "HYDRA";
         case 'ꕄ' -> "DRACULA";
         case 'ꕅ' -> "VAMPIRE";
         case 'ꕈ' -> "COBRA";
         case 'ꕉ' -> "PEGAS";
         case 'ꕒ' -> "RABBIT";
         case 'ꕖ' -> "BUNNY";
         case 'ꕠ' -> "D.HELPER";
      };
   }
}
