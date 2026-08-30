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


import net.minecraft.client.gui.DrawContext;

@nGBvL
public class gn2ASRHbbOqb {
   public float x;
   public float y;
   public float size;
   public float arcThickness;
   public float degree;
   public float rotation;
   public float outlineThickness;
   public int fillColor;
   public int outlineColor;

   public gn2ASRHbbOqb(float x, float y, float size, float arcThickness, float degree, float rotation, float outlineThickness, int fillColor, int outlineColor) {
      this.x = x;
      this.y = y;
      this.size = size;
      this.arcThickness = arcThickness;
      this.degree = degree;
      this.rotation = rotation;
      this.outlineThickness = outlineThickness;
      this.fillColor = fillColor;
      this.outlineColor = outlineColor;
   }
   public gn2ASRHbbOqb() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public float arcThickness() { return this.arcThickness; }
   public float degree() { return this.degree; }
   public float rotation() { return this.rotation; }
   public float outlineThickness() { return this.outlineThickness; }
   public int fillColor() { return this.fillColor; }
   public int outlineColor() { return this.outlineColor; }

   public void render(DrawContext var1) {
      yrlYZfGNSf.getInstance().draw(var1, this);
   }

   public boolean visible() {
      return this.size > 0.0F
         && this.arcThickness > 0.0F
         && this.degree > 0.0F
         && this.outlineThickness > 0.0F
         && (this.fillColor >>> 24 != 0 || this.outlineColor >>> 24 != 0);
   }
}
