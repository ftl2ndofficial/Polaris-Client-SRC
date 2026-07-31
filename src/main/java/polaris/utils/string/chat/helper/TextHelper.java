package polaris.utils.string.chat.helper;

import net.minecraft.text.Text;
import net.minecraft.text.MutableText;
import polaris.utils.color.ColorAssist;

public class TextHelper {
    public static Text applyGradient(String text, GradientStyle style, int color1, int color2, boolean bold) {
        String value = text == null ? "" : text;
        return switch (style.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> TextHelper.halfSplitGradient(value, color1, color2, bold);
            case 1 -> TextHelper.fullGradient(value, color1, color2, bold);
            case 2 -> TextHelper.astolfoGradient(value, bold);
            case 3 -> TextHelper.twoColorFade(value, color1, color2, bold);
        };
    }

    private static Text halfSplitGradient(String text, int color1, int color2, boolean bold) {
        MutableText result = Text.empty();
        int midPoint = text.length() / 2;
        for (int i = 0; i < text.length(); ++i) {
            int color = i < midPoint ? color1 : color2;
            result.append((Text)Text.literal((String)String.valueOf(text.charAt(i))).styled(style -> style.withColor(color).withBold(Boolean.valueOf(bold))));
        }
        return result;
    }

    private static Text fullGradient(String text, int color1, int color2, boolean bold) {
        MutableText result = Text.empty();
        int divisor = Math.max(1, text.length() - 1);
        for (int i = 0; i < text.length(); ++i) {
            float ratio = (float)i / (float)divisor;
            int color = ColorAssist.interpolate(color1, color2, ratio);
            result.append((Text)Text.literal((String)String.valueOf(text.charAt(i))).styled(style -> style.withColor(color).withBold(Boolean.valueOf(bold))));
        }
        return result;
    }

    private static Text astolfoGradient(String text, boolean bold) {
        MutableText result = Text.empty();
        for (int i = 0; i < text.length(); ++i) {
            int color = ColorAssist.astolfo(10, i, 0.7f, 0.7f, 1.0f);
            result.append((Text)Text.literal((String)String.valueOf(text.charAt(i))).styled(style -> style.withColor(color).withBold(Boolean.valueOf(bold))));
        }
        return result;
    }

    private static Text twoColorFade(String text, int color1, int color2, boolean bold) {
        MutableText result = Text.empty();
        int divisor = Math.max(1, text.length() - 1);
        for (int i = 0; i < text.length(); ++i) {
            float ratio = (float)i / (float)divisor;
            int color = ColorAssist.interpolateColor(color1, color2, ratio);
            result.append((Text)Text.literal((String)String.valueOf(text.charAt(i))).styled(style -> style.withColor(color).withBold(Boolean.valueOf(bold))));
        }
        return result;
    }

    public static Text applyPredefinedGradient(String text, String gradientName, boolean bold) {
        String gradient;
        return switch (gradient = gradientName == null ? "" : gradientName.toLowerCase()) {
            case "red_blue" -> TextHelper.applyGradient(text, GradientStyle.HALF_SPLIT, ColorAssist.red, ColorAssist.toColor("#0000FF"), bold);
            case "green_purple" -> TextHelper.applyGradient(text, GradientStyle.HALF_SPLIT, ColorAssist.green, ColorAssist.toColor("#800080"), bold);
            case "yellow_cyan" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.yellow, ColorAssist.toColor("#00FFFF"), bold);
            case "orange_magenta" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.orange, ColorAssist.toColor("#FF00FF"), bold);
            case "astolfo" -> TextHelper.applyGradient(text, GradientStyle.ASTOLFO, 0, 0, bold);
            case "blue_green_fade" -> TextHelper.applyGradient(text, GradientStyle.TWO_COLOR_FADE, ColorAssist.toColor("#0000FF"), ColorAssist.green, bold);
            case "purple_red_fade" -> TextHelper.applyGradient(text, GradientStyle.TWO_COLOR_FADE, ColorAssist.toColor("#800080"), ColorAssist.red, bold);
            case "cyan_orange_fade" -> TextHelper.applyGradient(text, GradientStyle.TWO_COLOR_FADE, ColorAssist.toColor("#00FFFF"), ColorAssist.orange, bold);
            case "white_black" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.colorForTextWhite$(), ColorAssist.colorForRectsBlack$(), bold);
            case "custom_purple" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.colorForTextCustom$(), ColorAssist.colorForRectsCustom$(), bold);
            case "black_light_purple" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.colorForRectsBlack$(), ColorAssist.toColor("#DA70D6"), bold);
            case "dark_red_bright_red" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.toColor("#8B0000"), ColorAssist.red, bold);
            case "dark_red" -> TextHelper.applyGradient(text, GradientStyle.HALF_SPLIT, ColorAssist.toColor("#8B0000"), ColorAssist.toColor("#8B0000"), bold);
            case "red_white" -> TextHelper.applyGradient(text, GradientStyle.HALF_SPLIT, ColorAssist.red, ColorAssist.colorForTextWhite$(), bold);
            case "purple_bright_pink" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.toColor("#800080"), ColorAssist.toColor("#FF69B4"), bold);
            case "pink_dark_pink" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.toColor("#FFC1CC"), ColorAssist.toColor("#C71585"), bold);
            case "bright_red" -> TextHelper.applyGradient(text, GradientStyle.HALF_SPLIT, ColorAssist.red, ColorAssist.red, bold);
            case "dark_green_bright_green" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.toColor("#006400"), ColorAssist.green, bold);
            case "red_orange" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.red, ColorAssist.orange, bold);
            case "turquoise_blue" -> TextHelper.applyGradient(text, GradientStyle.FULL_GRADIENT, ColorAssist.toColor("#40E0D0"), ColorAssist.toColor("#0000FF"), bold);
            default -> Text.literal((String)(text == null ? "" : text)).styled(style -> style.withColor(ColorAssist.colorForTextWhite$()).withBold(Boolean.valueOf(bold)));
        };
    }

    public static enum GradientStyle {
        HALF_SPLIT,
        FULL_GRADIENT,
        ASTOLFO,
        TWO_COLOR_FADE;

    }
}

