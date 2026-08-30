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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.registry.Registries;

@Ml5nP
public final class dhlJOxrSTTNu2O {
   public double worldY;
   public double worldZ;
   public final List<ZbDVWZKTBlhZnyKqRW> sortedRows;
   public int entries;
   public final List<WCfuqQITOFm> renderRows;
   public final Map<XOK7BlFSyd, ZbDVWZKTBlhZnyKqRW> rows = new LinkedHashMap<>();
   public double worldX;
   public double anchorY;
   public float alpha;

   public dhlJOxrSTTNu2O(Vec3d var1) {
      this.sortedRows = new ArrayList<>();
      this.renderRows = new ArrayList<>();
      this.worldX = var1.x;
      this.worldY = var1.y;
      this.worldZ = var1.z;
      this.anchorY = var1.y + 0.72;
   }

   public Vec3d vOB2j6B() {
      return new Vec3d(this.worldX, this.anchorY, this.worldZ);
   }

   public float apDCviAo() {
      return this.alpha;
   }

   public List<WCfuqQITOFm> TZHXgC4hwThj() {
      this.sortedRows.clear();
      this.sortedRows.addAll(this.rows.values());
      if (this.sortedRows.size() > 1) {
         this.sortedRows.sort(EspModule.COMPACT_ITEM_ROW_COMPARATOR);
      }

      this.renderRows.clear();

      for (ZbDVWZKTBlhZnyKqRW var2 : this.sortedRows) {
         this.renderRows.add(new WCfuqQITOFm(var2.y1chyL7(), var2.pomG5LZbPoCO(), var2.EOwJiOw()));
      }

      return this.renderRows;
   }

   public boolean Dy5LVHQ8lAhz(Vec3d var1) {
      double var2 = var1.x - this.worldX;
      double var4 = Math.abs(var1.y - this.worldY);
      double var6 = var1.z - this.worldZ;
      return var2 * var2 + var6 * var6 <= 7.29 && var4 <= 1.75;
   }

   public void OpAulvNROdy(ItemEntity var1, Vec3d var2, float var3) {
      double var4 = this.entries + 1.0;
      this.worldX = (this.worldX * this.entries + var2.x) / var4;
      this.worldY = (this.worldY * this.entries + var2.y) / var4;
      this.worldZ = (this.worldZ * this.entries + var2.z) / var4;
      this.anchorY = Math.max(this.anchorY, var2.y + 0.72);
      this.alpha = Math.max(this.alpha, var3);
      this.entries++;
      ItemStack var6 = var1.getStack();
      String var7 = EspModule.qNHJLybQFFw(var6.getName().getString());
      String var8 = Registries.ITEM.getId(var6.getItem()).toString();
      XOK7BlFSyd var9 = new XOK7BlFSyd(var8, var7);
      this.rows.computeIfAbsent(var9, var3x -> new ZbDVWZKTBlhZnyKqRW(var6.copy(), var8, var7)).LG8l00ugi(var6.getCount());
   }
}
