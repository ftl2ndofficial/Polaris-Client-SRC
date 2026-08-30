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
import java.util.List;

@SRt3sbY
@esYAbDw
public class uZIUVyHzmA {
   public float rotationY;
   public List<yeEMwKTIEPkuLJG> childCubes;
   public float positionX;
   public float rotationX;
   public boolean isHidden;
   public float rotationZ;
   public uZIUVyHzmA parent;
   public List<uZIUVyHzmA> childBones = new ArrayList<>();
   public float pivotZ;
   public float scaleX;
   public float positionY;
   public float scaleZ;
   public float pivotX;
   public float scaleY;
   public String name;
   public float positionZ;
   public float pivotY;

   public uZIUVyHzmA(String var1) {
      this.childCubes = new ArrayList<>();
      this.isHidden = false;
      this.rotationX = 0.0F;
      this.rotationY = 0.0F;
      this.rotationZ = 0.0F;
      this.positionX = 0.0F;
      this.positionY = 0.0F;
      this.positionZ = 0.0F;
      this.scaleX = 1.0F;
      this.scaleY = 1.0F;
      this.scaleZ = 1.0F;
      this.pivotX = 0.0F;
      this.pivotY = 0.0F;
      this.pivotZ = 0.0F;
      this.name = var1;
   }

   public float getRotationZ() {
      return this.rotationZ;
   }

   public float getPivotY() {
      return this.pivotY;
   }

   public void setPositionZ(float var1) {
      this.positionZ = var1;
   }

   public void setPivotX(float var1) {
      this.pivotX = var1;
   }

   public void setRotationZ(float var1) {
      this.rotationZ = var1;
   }

   public void setPositionX(float var1) {
      this.positionX = var1;
   }

   public float getPivotX() {
      return this.pivotX;
   }

   public void setScaleY(float var1) {
      this.scaleY = var1;
   }

   public float getScaleY() {
      return this.scaleY;
   }

   public float getPivotZ() {
      return this.pivotZ;
   }

   public void setScaleX(float var1) {
      this.scaleX = var1;
   }

   public float getScaleZ() {
      return this.scaleZ;
   }

   public void setRotationY(float var1) {
      this.rotationY = var1;
   }

   public float getRotationX() {
      return this.rotationX;
   }

   public void setPivotY(float var1) {
      this.pivotY = var1;
   }

   public void setRotationX(float var1) {
      this.rotationX = var1;
   }

   public void setPositionY(float var1) {
      this.positionY = var1;
   }

   public float getPositionX() {
      return this.positionX;
   }

   public float getPositionY() {
      return this.positionY;
   }

   public float getRotationY() {
      return this.rotationY;
   }

   public void setScaleZ(float var1) {
      this.scaleZ = var1;
   }

   public float getPositionZ() {
      return this.positionZ;
   }

   public float getScaleX() {
      return this.scaleX;
   }

   public void setPivotZ(float var1) {
      this.pivotZ = var1;
   }
}
