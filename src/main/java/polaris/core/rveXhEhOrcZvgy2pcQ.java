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

@Ml5nP
@nGBvL
public interface rveXhEhOrcZvgy2pcQ {
   void render(DrawContext var1, int var2, int var3, float var4);

   default boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return false;
   }

   default boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   default void renderPopup(DrawContext var1, int var2, int var3, float var4) {
   }

   default boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   default boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return false;
   }

   default boolean mouseClicked(double var1, double var3, int var5) {
      return false;
   }

   void layout(DND1FTOdUMF var1, float var2, float var3, float var4, float var5);

   default void closeTransient() {
   }

   default boolean hasOpenPopup() {
      return false;
   }

   default boolean popupMouseClicked(double var1, double var3, int var5) {
      return false;
   }

   default boolean charTyped(int var1, int var2) {
      return false;
   }

   default boolean capturesMouse() {
      return false;
   }
}
