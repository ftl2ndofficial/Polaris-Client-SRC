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


import com.google.gson.JsonObject;
import net.minecraft.util.Identifier;

@nGBvL
public class Sw4DPrJGq22pEVn4y {
   public final String name;
   public float y;
   public float adjustX;
   public float z;
   public float pitch;
   public float yaw;
   public float previewScale;
   public float x;
   public int textureWidth;
   public float scale;
   public Identifier textureId;
   public JxCyruNnVHR position = JxCyruNnVHR.HEAD;
   public float adjustY;
   public final int id;
   public String type;
   public float roll;
   public float height = 1.0F;
   public JsonObject animationJson;
   public final int category;
   public int textureHeight;
   public float previewY;
   public boolean equipped;
   public String rawModelJson;

   public Sw4DPrJGq22pEVn4y(String var1, int var2, int var3) {
      this.scale = 1.0F;
      this.previewScale = 1.0F;
      this.previewY = 0.0F;
      this.x = 0.0F;
      this.y = 0.0F;
      this.z = 0.0F;
      this.yaw = 0.0F;
      this.pitch = 0.0F;
      this.roll = 0.0F;
      this.equipped = false;
      this.adjustX = 0.0F;
      this.adjustY = 0.0F;
      this.type = "";
      this.name = var1;
      this.id = var2;
      this.category = var3;
   }

   public void setEquipped(boolean var1) {
      this.equipped = var1;
   }

   public float getAdjustY() {
      return this.adjustY;
   }

   public String getType() {
      return this.type;
   }

   public float getHeight() {
      return this.height;
   }

   public float getPreviewY() {
      return this.previewY;
   }

   public void setRawModelJson(String var1) {
      this.rawModelJson = var1;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public float getZ() {
      return this.z;
   }

   public JxCyruNnVHR getPosition() {
      return this.position;
   }

   public void setAdjustY(float var1) {
      this.adjustY = var1;
   }

   public void setType(String var1) {
      this.type = var1 != null ? var1 : "";
   }

   public void setPreviewScale(float var1) {
      this.previewScale = var1;
   }

   public Identifier getTextureId() {
      return this.textureId;
   }

   public void setPreviewY(float var1) {
      this.previewY = var1;
   }

   public float getRoll() {
      return this.roll;
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setPitch(float var1) {
      this.pitch = var1;
   }

   public float getX() {
      return this.x;
   }

   public float getAdjustX() {
      return this.adjustX;
   }

   public void setPosition(JxCyruNnVHR var1) {
      this.position = var1;
   }

   public int getId() {
      return this.id;
   }

   public void setTextureSize(int var1, int var2) {
      this.textureWidth = var1;
      this.textureHeight = var2;
   }

   public int getTextureWidth() {
      return this.textureWidth;
   }

   public float getY() {
      return this.y;
   }

   public void setY(float var1) {
      this.y = var1;
   }

   public boolean isWearable() {
      return !this.isGraffiti() && !"emote".equalsIgnoreCase(this.type);
   }

   public void setAdjustX(float var1) {
      this.adjustX = var1;
   }

   public void setZ(float var1) {
      this.z = var1;
   }

   public void setAnimationJson(JsonObject var1) {
      this.animationJson = var1;
   }

   public void setRoll(float var1) {
      this.roll = var1;
   }

   public int getTextureHeight() {
      return this.textureHeight;
   }

   public int getCategory() {
      return this.category;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setX(float var1) {
      this.x = var1;
   }

   public float getPreviewScale() {
      return this.previewScale;
   }

   public boolean isGraffiti() {
      return "graffiti".equalsIgnoreCase(this.type);
   }

   public float getYaw() {
      return this.yaw;
   }

   public String getRawModelJson() {
      return this.rawModelJson;
   }

   public JsonObject getAnimationJson() {
      return this.animationJson;
   }

   public boolean isEquipped() {
      return this.equipped;
   }

   public void setYaw(float var1) {
      this.yaw = var1;
   }

   public boolean isCape() {
      if ("cape".equalsIgnoreCase(this.type)) {
         return true;
      }

      String var1 = this.name != null ? this.name.toLowerCase() : "";
      return var1.contains("cape") || var1.contains("плащ");
   }

   public boolean isVanillaCapeAtlas() {
      return this.textureWidth >= 64
         && this.textureHeight >= 32
         && this.textureWidth % 64 == 0
         && this.textureHeight % 32 == 0
         && this.textureWidth / 64 == this.textureHeight / 32;
   }

   public void setTextureId(Identifier var1) {
      this.textureId = var1;
   }

   public float getScale() {
      return this.scale;
   }
}
