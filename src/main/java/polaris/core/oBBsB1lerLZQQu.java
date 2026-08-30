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

@dtp3NYrM8Z
@Ml5nP
@SRt3sbY
@nGBvL
public class oBBsB1lerLZQQu {
   public float rx = 6.0F;
   public float scale;
   public int color;
   public float rz;
   public List<float[]> vertices;
   public String name;
   public String id;
   public float ry = 6.0F;
   public List<int[]> edges;

   public oBBsB1lerLZQQu() {
      this.rz = 6.0F;
      this.scale = 1.0F;
      this.color = -1;
      this.id = "custom_" + System.currentTimeMillis();
      this.name = "Custom Particle";
      this.vertices = new ArrayList<>();
      this.edges = new ArrayList<>();
   }

   public oBBsB1lerLZQQu(String var1, String var2) {
      this.rz = 6.0F;
      this.scale = 1.0F;
      this.color = -1;
      this.id = var1;
      this.name = var2;
      this.vertices = new ArrayList<>();
      this.edges = new ArrayList<>();
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public static oBBsB1lerLZQQu createRing(String var0, String var1) {
      oBBsB1lerLZQQu var2 = new oBBsB1lerLZQQu(var0, var1);
      byte var3 = 12;
      float var4 = 0.5F;

      for (int var5 = 0; var5 < var3; var5++) {
         double var6 = var5 * Math.PI * 2.0 / var3;
         var2.addVertex((float)Math.cos(var6) * var4, 0.0F, (float)Math.sin(var6) * var4);
      }

      for (int var8 = 0; var8 < var3; var8++) {
         var2.addEdge(var8, (var8 + 1) % var3);
      }

      return var2;
   }

   public oBBsB1lerLZQQu copy(String var1, String var2) {
      oBBsB1lerLZQQu var3 = new oBBsB1lerLZQQu(var1, var2);

      for (float[] var5 : this.vertices) {
         var3.addVertex(var5[0], var5[1], var5[2]);
      }

      for (int[] var7 : this.edges) {
         var3.addEdge(var7[0], var7[1]);
      }

      var3.rx = this.rx;
      var3.ry = this.ry;
      var3.rz = this.rz;
      var3.scale = this.scale;
      var3.color = this.color;
      return var3;
   }

   public List<float[]> getVertices() {
      return this.vertices;
   }

   public float getRy() {
      return this.ry;
   }

   public void addEdge(int var1, int var2) {
      if (var1 != var2 && var1 >= 0 && var1 < this.vertices.size() && var2 >= 0 && var2 < this.vertices.size()) {
         for (int[] var4 : this.edges) {
            if (var4[0] == var1 && var4[1] == var2 || var4[0] == var2 && var4[1] == var1) {
               return;
            }
         }

         this.edges.add(new int[]{var1, var2});
      }
   }

   public float getScale() {
      return this.scale;
   }

   public void setRy(float var1) {
      this.ry = var1;
   }

   public void setRz(float var1) {
      this.rz = var1;
   }

   public float getRz() {
      return this.rz;
   }

   public void setVertices(List<float[]> var1) {
      this.vertices = var1;
   }

   public void setRx(float var1) {
      this.rx = var1;
   }

   public void removeEdge(int var1) {
      if (var1 >= 0 && var1 < this.edges.size()) {
         this.edges.remove(var1);
      }
   }

   public void removeVertex(int var1) {
      if (var1 >= 0 && var1 < this.vertices.size()) {
         this.vertices.remove(var1);
         this.edges.removeIf(var1x -> var1x[0] == var1 || var1x[1] == var1);

         for (int[] var3 : this.edges) {
            if (var3[0] > var1) {
               var3[0]--;
            }

            if (var3[1] > var1) {
               var3[1]--;
            }
         }
      }
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public static oBBsB1lerLZQQu createOctahedron(String var0, String var1) {
      oBBsB1lerLZQQu var2 = new oBBsB1lerLZQQu(var0, var1);
      float var3 = 0.55F;
      var2.addVertex(0.0F, var3, 0.0F);
      var2.addVertex(0.0F, -var3, 0.0F);
      var2.addVertex(var3, 0.0F, 0.0F);
      var2.addVertex(-var3, 0.0F, 0.0F);
      var2.addVertex(0.0F, 0.0F, var3);
      var2.addVertex(0.0F, 0.0F, -var3);
      var2.addEdge(0, 2);
      var2.addEdge(0, 3);
      var2.addEdge(0, 4);
      var2.addEdge(0, 5);
      var2.addEdge(1, 2);
      var2.addEdge(1, 3);
      var2.addEdge(1, 4);
      var2.addEdge(1, 5);
      var2.addEdge(2, 4);
      var2.addEdge(4, 3);
      var2.addEdge(3, 5);
      var2.addEdge(5, 2);
      return var2;
   }

   public static oBBsB1lerLZQQu createStar(String var0, String var1) {
      oBBsB1lerLZQQu var2 = new oBBsB1lerLZQQu(var0, var1);
      float var3 = 0.6F;
      float var4 = 0.25F;
      byte var5 = 5;
      var2.addVertex(0.0F, 0.0F, var4);
      var2.addVertex(0.0F, 0.0F, -var4);

      for (int var6 = 0; var6 < var5 * 2; var6++) {
         double var7 = var6 * Math.PI / var5;
         float var9 = var6 % 2 == 0 ? var3 : var4;
         var2.addVertex((float)Math.cos(var7) * var9, (float)Math.sin(var7) * var9, 0.0F);
      }

      for (int var10 = 0; var10 < var5 * 2; var10++) {
         int var11 = (var10 + 1) % (var5 * 2);
         int var8 = 2 + var10;
         int var12 = 2 + var11;
         var2.addEdge(var8, var12);
         var2.addEdge(0, var8);
         var2.addEdge(1, var8);
      }

      return var2;
   }

   public List<int[]> getEdges() {
      return this.edges;
   }

   public void setEdges(List<int[]> var1) {
      this.edges = var1;
   }

   public String getId() {
      return this.id;
   }

   public int getColor() {
      return this.color;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void addVertex(float var1, float var2, float var3) {
      this.vertices.add(new float[]{var1, var2, var3});
   }

   public vzc12Cma41Hd3B buildWireMesh() {
      if (!this.vertices.isEmpty() && !this.edges.isEmpty()) {
         ArrayList var1 = new ArrayList(this.edges.size() * 6);

         for (int[] var3 : this.edges) {
            int var4 = var3[0];
            int var5 = var3[1];
            if (var4 >= 0 && var4 < this.vertices.size() && var5 >= 0 && var5 < this.vertices.size()) {
               float[] var6 = this.vertices.get(var4);
               float[] var7 = this.vertices.get(var5);
               var1.add(var6[0]);
               var1.add(var6[1]);
               var1.add(var6[2]);
               var1.add(var7[0]);
               var1.add(var7[1]);
               var1.add(var7[2]);
            }
         }

         return vzc12Cma41Hd3B.fromList(var1);
      } else {
         return vzc12Cma41Hd3B.unitCube();
      }
   }

   public static oBBsB1lerLZQQu createPyramid(String var0, String var1) {
      oBBsB1lerLZQQu var2 = new oBBsB1lerLZQQu(var0, var1);
      float var3 = 0.5F;
      var2.addVertex(-var3, -var3, -var3);
      var2.addVertex(var3, -var3, -var3);
      var2.addVertex(var3, -var3, var3);
      var2.addVertex(-var3, -var3, var3);
      var2.addVertex(0.0F, var3, 0.0F);
      var2.addEdge(0, 1);
      var2.addEdge(1, 2);
      var2.addEdge(2, 3);
      var2.addEdge(3, 0);
      var2.addEdge(0, 4);
      var2.addEdge(1, 4);
      var2.addEdge(2, 4);
      var2.addEdge(3, 4);
      return var2;
   }

   public void setColor(int var1) {
      this.color = var1;
   }

   public float getRx() {
      return this.rx;
   }

   public String getName() {
      return this.name;
   }

   public static oBBsB1lerLZQQu createCube(String var0, String var1) {
      oBBsB1lerLZQQu var2 = new oBBsB1lerLZQQu(var0, var1);
      float var3 = 0.5F;
      var2.addVertex(-var3, -var3, -var3);
      var2.addVertex(var3, -var3, -var3);
      var2.addVertex(var3, var3, -var3);
      var2.addVertex(-var3, var3, -var3);
      var2.addVertex(-var3, -var3, var3);
      var2.addVertex(var3, -var3, var3);
      var2.addVertex(var3, var3, var3);
      var2.addVertex(-var3, var3, var3);
      var2.addEdge(0, 1);
      var2.addEdge(1, 2);
      var2.addEdge(2, 3);
      var2.addEdge(3, 0);
      var2.addEdge(4, 5);
      var2.addEdge(5, 6);
      var2.addEdge(6, 7);
      var2.addEdge(7, 4);
      var2.addEdge(0, 4);
      var2.addEdge(1, 5);
      var2.addEdge(2, 6);
      var2.addEdge(3, 7);
      return var2;
   }
}
