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


import java.util.Map;
import net.minecraft.client.texture.TextureSetup;

@SRt3sbY
@VaQXV
@Ml5nP
@dtp3NYrM8Z
public class mHq1VGiHAK {
   public String path;
   public Map<Integer, YRrHRkfCwA2iE> glyphs;
   public YRrHRkfCwA2iE[] asciiGlyphs;
   public TextureSetup textureSetup;
   public float fontSize;
   public float distanceRange;

   public mHq1VGiHAK(String path, Map<Integer, YRrHRkfCwA2iE> glyphs, YRrHRkfCwA2iE[] asciiGlyphs, TextureSetup textureSetup, float fontSize, float distanceRange) {
      this.path = path;
      this.glyphs = glyphs;
      this.asciiGlyphs = asciiGlyphs;
      this.textureSetup = textureSetup;
      this.fontSize = fontSize;
      this.distanceRange = distanceRange;
   }
   public mHq1VGiHAK() {}

   public String path() { return this.path; }
   public Map<Integer, YRrHRkfCwA2iE> glyphs() { return this.glyphs; }
   public YRrHRkfCwA2iE[] asciiGlyphs() { return this.asciiGlyphs; }
   public TextureSetup textureSetup() { return this.textureSetup; }
   public float fontSize() { return this.fontSize; }
   public float distanceRange() { return this.distanceRange; }

   public mHq1VGiHAK SOwENHYENm(TextureSetup var1) {
      return new mHq1VGiHAK(this.path, this.glyphs, this.asciiGlyphs, var1, this.fontSize, this.distanceRange);
   }

   public boolean mhXFEQFB() {
      return !this.glyphs.isEmpty();
   }
}
