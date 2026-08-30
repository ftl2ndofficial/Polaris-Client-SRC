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

@esYAbDw
@VaQXV
@SRt3sbY
public final class dpYHSheB4i1Dyvx {
   public dpYHSheB4i1Dyvx() {
   }

   public static int colorAt(List<q682VXU8lImpKOsoCc> var0, int var1, int var2) {
      int var3 = 0;

      for (Object var5Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var5 = (q682VXU8lImpKOsoCc) var5Obj;
         if (var5 != null && var5.text() != null) {
            String var6 = var5.text();
            int var7 = var3 + var6.length();
            if (var1 >= var3 && var1 < var7) {
               return var5.color();
            }

            var3 = var7;
         }
      }

      return var2;
   }

   public static boolean isClosingDecorator(char var0) {
      return var0 == ']' || var0 == ')' || var0 == '}' || var0 == '>';
   }

   public static boolean isOpeningDecorator(char var0) {
      return var0 == '[' || var0 == '(' || var0 == '{' || var0 == '<';
   }

   public static List<q682VXU8lImpKOsoCc> list(FontFamily var0, String var1, int var2) {
      return var1 != null && !var1.isBlank() ? List.of(new q682VXU8lImpKOsoCc(var0, var1.trim(), var2)) : Collections.emptyList();
   }

   public static void addTagPart(List<q682VXU8lImpKOsoCc> var0, FontFamily var1, String var2, int var3, float var4) {
      if (var2 != null && !var2.isBlank()) {
         boolean var5 = Character.isWhitespace(var2.charAt(0));
         String var6 = var2.trim();
         if (var0.isEmpty()) {
            var5 = false;
         }

         if (var5) {
            var6 = " " + var6;
         } else if (!var0.isEmpty() && !((q682VXU8lImpKOsoCc)var0.get(var0.size() - 1)).text().endsWith(" ") && !var6.startsWith("[") && !var6.startsWith("x")) {
            var6 = " " + var6;
         }

         var0.add(new q682VXU8lImpKOsoCc(var1, var6, var3, var4));
      }
   }

   public static void appendRaw(List<q682VXU8lImpKOsoCc> var0, FontFamily var1, String var2, int var3, float var4) {
      if (var2 != null && !var2.isEmpty()) {
         if (!var0.isEmpty()) {
            q682VXU8lImpKOsoCc var5 = (q682VXU8lImpKOsoCc)var0.get(var0.size() - 1);
            if (var5.font() == var1 && var5.color() == var3 && var5.yOffset() == var4) {
               var0.set(var0.size() - 1, new q682VXU8lImpKOsoCc(var1, var5.text() + var2, var3, var4));
               return;
            }
         }

         var0.add(new q682VXU8lImpKOsoCc(var1, var2, var3, var4));
      }
   }

   public static boolean isCompactPrefixChar(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '.' || var0 == '+' || var0 == '_' || var0 == '-';
   }

   public static List<q682VXU8lImpKOsoCc> trim(List<q682VXU8lImpKOsoCc> var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = 0;
         int var2 = textLength(var0);
         int var3 = var2;

         while (var1 < var3 && Character.isWhitespace(wxTMFOxwkc(var0, var1))) {
            var1++;
         }

         while (var3 > var1 && Character.isWhitespace(wxTMFOxwkc(var0, var3 - 1))) {
            var3--;
         }

         return var1 == 0 && var3 == var2 ? var0 : slice(var0, var1, var3);
      } else {
         return Collections.emptyList();
      }
   }

   public static float YO6yJGMzMg(List<q682VXU8lImpKOsoCc> var0) {
      if (var0 != null && !var0.isEmpty()) {
         for (Object var2Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var2 = (q682VXU8lImpKOsoCc) var2Obj;
            if (var2 != null && var2.text() != null && !var2.text().isBlank()) {
               return var2.yOffset();
            }
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   public static void addTagParts(List<q682VXU8lImpKOsoCc> var0, List<q682VXU8lImpKOsoCc> var1) {
      List var2 = trim(var1);
      if (!var2.isEmpty()) {
         if (!var0.isEmpty() && flcq4jroAy(((q682VXU8lImpKOsoCc)var0.get(var0.size() - 1)).text(), ((q682VXU8lImpKOsoCc)var2.get(0)).text())) {
            q682VXU8lImpKOsoCc var3 = (q682VXU8lImpKOsoCc)var2.get(0);
            var0.add(new q682VXU8lImpKOsoCc(var3.font(), " ", var3.color()));
         }

         var0.addAll(var2);
      }
   }

   public static void appendRaw(List<q682VXU8lImpKOsoCc> var0, FontFamily var1, String var2, int var3) {
      appendRaw(var0, var1, var2, var3, 0.0F);
   }

   public static String aFiVT8lYxBSy(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (!Character.isWhitespace(var3)) {
            var1.append(var3);
         }
      }

      return var1.toString();
   }

   public static void addTagPart(List<q682VXU8lImpKOsoCc> var0, FontFamily var1, String var2, int var3) {
      addTagPart(var0, var1, var2, var3, 0.0F);
   }

   public static List<q682VXU8lImpKOsoCc> concat(List<q682VXU8lImpKOsoCc> var0, List<q682VXU8lImpKOsoCc> var1) {
      ArrayList var2 = new ArrayList();
      qW6wxBwuZbi(var2, var0);
      qW6wxBwuZbi(var2, var1);
      return var2;
   }

   public static String plainText(List<q682VXU8lImpKOsoCc> var0) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var1 = new StringBuilder(textLength(var0));

         for (Object var3Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var3 = (q682VXU8lImpKOsoCc) var3Obj;
            if (var3 != null && var3.text() != null) {
               var1.append(var3.text());
            }
         }

         return var1.toString();
      } else {
         return "";
      }
   }

   public static List<q682VXU8lImpKOsoCc> join(List<q682VXU8lImpKOsoCc> var0, List<q682VXU8lImpKOsoCc> var1) {
      ArrayList var2 = new ArrayList();
      addTagParts(var2, var0);
      addTagParts(var2, var1);
      return var2;
   }

   public static List<q682VXU8lImpKOsoCc> compactToSingleTextPart(List<q682VXU8lImpKOsoCc> var0, FontFamily var1, int var2) {
      List var3 = trim(stripOuterDecorators(var0));
      if (var3.isEmpty()) {
         return Collections.emptyList();
      }

      String var4 = plainText(var3);
      if (!zXkBmwOO(var4) && !Asnbse5IE(var3)) {
         return var3;
      }

      String var5 = aFiVT8lYxBSy(var4);
      return var5.isBlank() ? Collections.emptyList() : List.of(new q682VXU8lImpKOsoCc(var1, var5, boxdmhEc(var3, var2), YO6yJGMzMg(var3)));
   }

   public static List<q682VXU8lImpKOsoCc> retagFont(List<q682VXU8lImpKOsoCc> var0, FontFamily var1) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList var2 = new ArrayList(var0.size());

         for (Object var4Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var4 = (q682VXU8lImpKOsoCc) var4Obj;
            if (var4 != null && var4.text() != null && !var4.text().isBlank()) {
               var2.add(new q682VXU8lImpKOsoCc(var1, var4.text(), var4.color(), var4.yOffset()));
            }
         }

         return var2;
      } else {
         return Collections.emptyList();
      }
   }

   public static List<q682VXU8lImpKOsoCc> stripOuterDecorators(List<q682VXU8lImpKOsoCc> var0) {
      List var1 = trim(var0);

      boolean var2;
      do {
         var2 = false;
         String var3 = plainText(var1);
         if (var3.length() >= 2 && isOpeningDecorator(var3.charAt(0)) && isClosingDecorator(var3.charAt(var3.length() - 1))) {
            var1 = trim(slice(var1, 1, var3.length() - 1));
            var2 = true;
         } else {
            while (!var3.isEmpty() && isLooseDecorator(var3.charAt(0))) {
               var1 = trim(slice(var1, 1, var3.length()));
               var3 = plainText(var1);
               var2 = true;
            }

            while (!var3.isEmpty() && isLooseDecorator(var3.charAt(var3.length() - 1))) {
               var1 = trim(slice(var1, 0, var3.length() - 1));
               var3 = plainText(var1);
               var2 = true;
            }
         }
      } while (var2);

      return var1;
   }

   public static int boxdmhEc(List<q682VXU8lImpKOsoCc> var0, int var1) {
      if (var0 != null && !var0.isEmpty()) {
         for (Object var3Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var3 = (q682VXU8lImpKOsoCc) var3Obj;
            if (var3 != null && var3.text() != null && !var3.text().isBlank()) {
               return var3.color();
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static char wxTMFOxwkc(List<q682VXU8lImpKOsoCc> var0, int var1) {
      int var2 = 0;

      for (Object var4Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var4 = (q682VXU8lImpKOsoCc) var4Obj;
         if (var4 != null && var4.text() != null) {
            String var5 = var4.text();
            int var6 = var2 + var5.length();
            if (var1 >= var2 && var1 < var6) {
               return var5.charAt(var1 - var2);
            }

            var2 = var6;
         }
      }

      return '\u0000';
   }

   public static List<q682VXU8lImpKOsoCc> withYOffset(List<q682VXU8lImpKOsoCc> var0, float var1) {
      if (var0 != null && !var0.isEmpty()) {
         if (var1 == 0.0F) {
            return var0;
         }

         ArrayList var2 = new ArrayList(var0.size());

         for (Object var4Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var4 = (q682VXU8lImpKOsoCc) var4Obj;
            if (var4 != null) {
               var2.add(var4.withYOffset(var1));
            }
         }

         return var2;
      } else {
         return Collections.emptyList();
      }
   }

   public static List<q682VXU8lImpKOsoCc> compactLetterSpaced(List<q682VXU8lImpKOsoCc> var0) {
      List var1 = trim(var0);
      if (!zXkBmwOO(plainText(var1))) {
         return var1;
      }

      ArrayList var2 = new ArrayList();

      for (Object var4Obj : (List<?>)var1) { q682VXU8lImpKOsoCc var4 = (q682VXU8lImpKOsoCc) var4Obj;
         if (var4 != null && var4.text() != null) {
            String var5 = var4.text();

            for (int var6 = 0; var6 < var5.length(); var6++) {
               char var7 = var5.charAt(var6);
               if (!Character.isWhitespace(var7)) {
                  appendRaw(var2, var4.font(), String.valueOf(var7), var4.color(), var4.yOffset());
               }
            }
         }
      }

      return var2;
   }

   public static void qW6wxBwuZbi(List<q682VXU8lImpKOsoCc> var0, List<q682VXU8lImpKOsoCc> var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (Object var3Obj : (List<?>)var1) { q682VXU8lImpKOsoCc var3 = (q682VXU8lImpKOsoCc) var3Obj;
            if (var3 != null) {
               appendRaw(var0, var3.font(), var3.text(), var3.color());
            }
         }
      }
   }

   public static boolean flcq4jroAy(String var0, String var1) {
      if (var0 == null || var0.isEmpty() || var1 == null || var1.isEmpty()) {
         return false;
      } else if (!var0.endsWith(" ") && !Character.isWhitespace(var1.charAt(0))) {
         char var2 = var1.charAt(0);
         return var2 != ']' && var2 != ')' && var2 != '}' && var2 != '>' && var2 != ',' && var2 != '.' && var2 != ':' && var2 != ';';
      } else {
         return false;
      }
   }

   public static String clean(String var0) {
      if (var0 != null && !var0.isBlank()) {
         StringBuilder var1 = new StringBuilder(var0.length());
         boolean var2 = false;

         for (int var3 = 0; var3 < var0.length(); var3++) {
            char var4 = var0.charAt(var3);
            if (var2) {
               var2 = false;
            } else if (var4 == 167) {
               var2 = true;
            } else if (!Character.isISOControl(var4)) {
               var1.append(var4);
            }
         }

         return var1.toString().trim();
      } else {
         return "";
      }
   }

   public static boolean Asnbse5IE(List<q682VXU8lImpKOsoCc> var0) {
      int var1 = 0;
      int var2 = 0;
      if (var0 != null && !var0.isEmpty()) {
         for (Object var4Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var4 = (q682VXU8lImpKOsoCc) var4Obj;
            if (var4 != null && var4.text() != null && !var4.text().isBlank()) {
               int var5 = 0;
               String var6 = var4.text();

               for (int var7 = 0; var7 < var6.length(); var7++) {
                  char var8 = var6.charAt(var7);
                  if (!Character.isWhitespace(var8)) {
                     if (!isCompactPrefixChar(var8)) {
                        return false;
                     }

                     var5++;
                     var2++;
                  }
               }

               if (var5 > 1) {
                  return false;
               }

               if (var5 == 1) {
                  var1++;
               }
            }
         }

         return var1 >= 2 && var2 >= 2;
      } else {
         return false;
      }
   }

   public static boolean btDG7jOb(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (Character.isWhitespace(var0.charAt(var1))) {
            return true;
         }
      }

      return false;
   }

   public static boolean zXkBmwOO(String var0) {
      if (var0 != null && !var0.isBlank() && btDG7jOb(var0)) {
         String[] var1 = var0.trim().split("\\s+");
         if (var1.length < 2) {
            return false;
         }

         for (String var5 : var1) {
            if (var5.length() != 1 || !isCompactPrefixChar(var5.charAt(0))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int textLength(List<q682VXU8lImpKOsoCc> var0) {
      int var1 = 0;
      if (var0 == null) {
         return var1;
      }

      for (Object var3Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var3 = (q682VXU8lImpKOsoCc) var3Obj;
         if (var3 != null && var3.text() != null) {
            var1 += var3.text().length();
         }
      }

      return var1;
   }

   public static boolean isLooseDecorator(char var0) {
      return isOpeningDecorator(var0) || isClosingDecorator(var0) || var0 == '|' || var0 == ':' || var0 == '-' || var0 == 187 || var0 == 171;
   }

   public static List<q682VXU8lImpKOsoCc> slice(List<q682VXU8lImpKOsoCc> var0, int var1, int var2) {
      if (var0 != null && !var0.isEmpty() && var2 > var1) {
         ArrayList var3 = new ArrayList();
         int var4 = 0;

         for (Object var6Obj : (List<?>)var0) { q682VXU8lImpKOsoCc var6 = (q682VXU8lImpKOsoCc) var6Obj;
            if (var6 != null && var6.text() != null && !var6.text().isEmpty()) {
               String var7 = var6.text();
               int var8 = var4;
               int var9 = var4 + var7.length();
               if (var9 <= var1) {
                  var4 = var9;
               } else {
                  if (var8 >= var2) {
                     break;
                  }

                  int var10 = Math.max(0, var1 - var8);
                  int var11 = Math.min(var7.length(), var2 - var8);
                  if (var10 < var11) {
                     appendRaw(var3, var6.font(), var7.substring(var10, var11), var6.color(), var6.yOffset());
                  }

                  var4 = var9;
               }
            }
         }

         return var3;
      } else {
         return Collections.emptyList();
      }
   }
}
