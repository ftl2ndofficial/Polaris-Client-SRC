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


@Ml5nP
@dtp3NYrM8Z
@nGBvL
public class ammBKdX4ALatw {
   public String id;
   public String name;
   public String description;
   public int primaryAccent;
   public int secondaryAccent;
   public int surfaceColor;
   public boolean official;

   public ammBKdX4ALatw(String id, String name, String description, int primaryAccent, int secondaryAccent, int surfaceColor, boolean official) {
      this.id = id;
      this.name = name;
      this.description = description;
      this.primaryAccent = primaryAccent;
      this.secondaryAccent = secondaryAccent;
      this.surfaceColor = surfaceColor;
      this.official = official;
   }
   public ammBKdX4ALatw() {}

   public String id() { return this.id; }
   public String name() { return this.name; }
   public String description() { return this.description; }
   public int primaryAccent() { return this.primaryAccent; }
   public int secondaryAccent() { return this.secondaryAccent; }
   public int surfaceColor() { return this.surfaceColor; }
   public boolean official() { return this.official; }

   public static final ammBKdX4ALatw VIOLET = new ammBKdX4ALatw(
      "electric_violet",
      "Electric Violet",
      "Яркий ультрафиолетовый неон",
      ColorUtil.rgba(155, 67, 228, 255),
      ColorUtil.rgba(180, 80, 250, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw EMERALD = new ammBKdX4ALatw(
      "emerald_toxic",
      "Emerald Toxic",
      "Изумрудно-зелёный ядовитый стиль",
      ColorUtil.rgba(0, 230, 118, 255),
      ColorUtil.rgba(16, 185, 129, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw CRIMSON = new ammBKdX4ALatw(
      "crimson_blood",
      "Crimson Blood",
      "Агрессивная тёмно-красная рубиновая тема",
      ColorUtil.rgba(255, 51, 102, 255),
      ColorUtil.rgba(230, 57, 70, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw POLAIRIS = new ammBKdX4ALatw(
      "polairis_purple",
      "Polairis Purple",
      "Официальная тёмно-фиолетовая тема",
      ColorUtil.rgba(127, 90, 240, 255),
      ColorUtil.rgba(148, 87, 235, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw EXPENSIVE = new ammBKdX4ALatw(
      "expensive_rose",
      "Expensive Rose",
      "Яркая стильная неон-розовая палитра",
      ColorUtil.rgba(255, 42, 133, 255),
      ColorUtil.rgba(255, 85, 163, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw CYBER_CYAN = new ammBKdX4ALatw(
      "cyber_cyan",
      "Cyber Cyan",
      "Ледяная киберпанк аквамариновая тема",
      ColorUtil.rgba(0, 242, 254, 255),
      ColorUtil.rgba(79, 172, 254, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw SUNSET = new ammBKdX4ALatw(
      "amber_sunset",
      "Amber Sunset",
      "Теплая закатно-оранжевая эстетика",
      ColorUtil.rgba(255, 159, 67, 255),
      ColorUtil.rgba(255, 107, 107, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
   public static final ammBKdX4ALatw PLATINUM = new ammBKdX4ALatw(
      "platinum_snow",
      "Platinum Snow",
      "Минималистичный бежево-белый стиль",
      ColorUtil.rgba(224, 224, 233, 255),
      ColorUtil.rgba(255, 255, 255, 255),
      ColorUtil.rgba(27, 27, 28, 255),
      true
   );
}
