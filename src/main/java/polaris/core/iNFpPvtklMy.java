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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;

@Ml5nP
@dtp3NYrM8Z
@nGBvL
public final class iNFpPvtklMy {
   public static final iNFpPvtklMy INSTANCE = new iNFpPvtklMy();
   public final MinecraftClient mc;
   public final List<dA6MGdHTJSPY> wayList = new ArrayList<>();
   public final eGsgai5qLnMkTdJjy renderer;

   public iNFpPvtklMy() {
      this.mc = MinecraftClient.getInstance();
      this.renderer = new eGsgai5qLnMkTdJjy();
   }

   public void clearList() {
      this.wayList.clear();
   }

   public List<Path> p6DPIKLjY7gO() {
      ArrayList var1 = new ArrayList();
      var1.add(bCg3TgNobM5lczCU.root().resolve("waypoints.cataclysm"));
      var1.add(bCg3TgNobM5lczCU.root().resolve("ways.cataclysm"));
      var1.add(lOCoq7SFAn.legacyDirectory().resolve("waypoints.cataclysm"));
      Path var2 = lOCoq7SFAn.rootDirectory().getParent();
      if (var2 != null) {
         var1.add(var2.resolve("cataclysm").resolve("configs").resolve("defaults").resolve("waypoints.cataclysm"));
      }

      return var1;
   }

   public void clearListAndSave() {
      this.clearList();
      this.save();
   }

   public List<String> getWayNames() {
      return this.wayList.stream().map(dA6MGdHTJSPY::name).collect(Collectors.toList());
   }

   public static String fNjj2hoVcFS(String var0) {
      return var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
   }

   public int size() {
      return this.wayList.size();
   }

   public List<dA6MGdHTJSPY> getWaysForServer(String var1) {
      return this.wayList.stream().filter(var2 -> this.Ne37NJVRVn(var2, var1)).collect(Collectors.toList());
   }

   public void deleteWay(String var1) {
      this.deleteWay(var1, this.getCurrentServer());
   }

   public boolean hasWay(String var1) {
      return this.hasWay(var1, this.getCurrentServer());
   }

   public void deleteWayAndSave(String var1, String var2) {
      this.deleteWay(var1, var2);
      this.save();
   }

   public static iNFpPvtklMy getInstance() {
      return INSTANCE;
   }

   public String getCurrentServer() {
      return this.mc.getNetworkHandler() != null && this.mc.getNetworkHandler().getServerInfo() != null ? fNjj2hoVcFS(this.mc.getNetworkHandler().getServerInfo().address) : "";
   }

   public boolean Ne37NJVRVn(dA6MGdHTJSPY var1, String var2) {
      return fNjj2hoVcFS(var1.server()).equals(fNjj2hoVcFS(var2));
   }

   public boolean aNhtzIot(Vec3d var1) {
      Camera var2 = this.mc.gameRenderer.getCamera();
      if (var2 != null && var2.isReady()) {
         Vec3d var3 = var2.getCameraPos();
         Vec3d var4 = var1.subtract(var3);
         double var5 = Math.toRadians(var2.getYaw());
         double var7 = Math.toRadians(var2.getPitch());
         double var9 = Math.cos(var7);
         Vec3d var11 = new Vec3d(-Math.sin(var5) * var9, -Math.sin(var7), Math.cos(var5) * var9);
         return var11.dotProduct(var4) > 0.0;
      } else {
         return false;
      }
   }

   public int clearServerAndSave(String var1) {
      int var2 = this.clearServer(var1);
      this.save();
      return var2;
   }

   public Optional<dA6MGdHTJSPY> getWay(String var1) {
      return this.getWay(var1, this.getCurrentServer());
   }

   public boolean Ck2mzUgHD(dA6MGdHTJSPY var1, String var2, String var3) {
      return var1.name().equalsIgnoreCase(var2) && this.Ne37NJVRVn(var1, var3);
   }

   public Optional<dA6MGdHTJSPY> getWay(String var1, String var2) {
      return this.wayList.stream().filter(var3 -> this.Ck2mzUgHD(var3, var1, var2)).findFirst();
   }

   public JsonArray q2oDNmnd3vqQ() {
      JsonObject var1 = bCg3TgNobM5lczCU.readObject("ways.polaris");
      if (var1.has("ways") && var1.get("ways").isJsonArray()) {
         return var1.getAsJsonArray("ways");
      }

      JsonArray var2 = this.wdYGHNFCO();
      return var2 == null ? new JsonArray() : var2;
   }

   public int clearServer(String var1) {
      int var2 = this.wayList.size();
      this.wayList.removeIf(var2x -> this.Ne37NJVRVn(var2x, var1));
      return var2 - this.wayList.size();
   }

   public void setWays(List<dA6MGdHTJSPY> var1) {
      this.wayList.clear();
      if (var1 != null) {
         this.wayList.addAll(var1);
      }
   }

   public eGsgai5qLnMkTdJjy renderer() {
      return this.renderer;
   }

   public void addWay(String var1, BlockPos var2, String var3) {
      this.wayList.add(new dA6MGdHTJSPY(var1, var2, fNjj2hoVcFS(var3)));
   }

   public JsonArray wdYGHNFCO() {
      for (Path var2 : this.p6DPIKLjY7gO()) {
         if (var2 != null && Files.exists(var2)) {
            try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               JsonElement var4 = JsonParser.parseReader(var3);
               if (var4 != null && var4.isJsonArray()) {
                  return var4.getAsJsonArray();
               }

               if (var4 != null && var4.isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject();
                  if (var5.has("ways") && var5.get("ways").isJsonArray()) {
                     return var5.getAsJsonArray("ways");
                  }
               }
            } catch (Exception var9) {
            }
         }
      }

      return null;
   }

   public boolean isEmpty() {
      return this.wayList.isEmpty();
   }

   public void deleteWay(String var1, String var2) {
      this.wayList.removeIf(var3 -> this.Ck2mzUgHD(var3, var1, var2));
   }

   public List<dA6MGdHTJSPY> getWayList() {
      return this.wayList;
   }

   public void load() {
      this.wayList.clear();

      for (JsonElement var3 : this.q2oDNmnd3vqQ()) {
         if (var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject();
            String var5 = var4.has("name") ? var4.get("name").getAsString() : "";
            String var6 = var4.has("server") ? var4.get("server").getAsString() : "";
            int var7 = var4.has("x") ? var4.get("x").getAsInt() : 0;
            int var8 = var4.has("y") ? var4.get("y").getAsInt() : 0;
            int var9 = var4.has("z") ? var4.get("z").getAsInt() : 0;
            if (!var5.isBlank()) {
               this.wayList.add(new dA6MGdHTJSPY(var5, new BlockPos(var7, var8, var9), fNjj2hoVcFS(var6)));
            }
         }
      }
   }

   public List<String> getWayNamesForServer(String var1) {
      return this.wayList.stream().filter(var2 -> this.Ne37NJVRVn(var2, var1)).map(dA6MGdHTJSPY::name).collect(Collectors.toList());
   }

   public void deleteWayAndSave(String var1) {
      this.deleteWay(var1);
      this.save();
   }

   public boolean hasWay(String var1, String var2) {
      return this.wayList.stream().anyMatch(var3 -> this.Ck2mzUgHD(var3, var1, var2));
   }

   public void save() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (dA6MGdHTJSPY var4 : (java.util.Collection<dA6MGdHTJSPY>)(java.util.Collection<?>)this.wayList) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("name", var4.name());
         var5.addProperty("server", var4.server());
         var5.addProperty("x", var4.pos().getX());
         var5.addProperty("y", var4.pos().getY());
         var5.addProperty("z", var4.pos().getZ());
         var2.add(var5);
      }

      var1.add("ways", var2);
      bCg3TgNobM5lczCU.write("ways.polaris", var1);
   }

   @F2Bz9ynN4nZas
   public void flCbwMaZUvU(Render3DEvent var1) {
      if (this.mc.player != null && this.mc.world != null && this.mc.gameRenderer != null && this.mc.getWindow() != null) {
         String var2 = this.getCurrentServer();
         if (!var2.isBlank() && !this.wayList.isEmpty()) {
            TbqiMNfauA var3 = cbVtGwBSrmoK0pSjvo.createProjectionContext(this.mc, var1.getPartialTicks());
            if (var3 != null) {
               Vec3d var4 = this.mc.player.getLerpedPos(var1.getPartialTicks());
               this.renderer.beginFrame();

               for (dA6MGdHTJSPY var6 : (java.util.Collection<dA6MGdHTJSPY>)(java.util.Collection<?>)this.getWaysForServer(var2)) {
                  Vec3d var7 = var6.pos().toCenterPos();
                  if (this.aNhtzIot(var7)) {
                     j3vDeeXg4AL8wrx var8 = cbVtGwBSrmoK0pSjvo.projectWorldToScreenSpace(var7, var3);
                     if (var8 != null) {
                        this.renderer.queue(this.mc, var6, var8, var4.distanceTo(var7));
                     }
                  }
               }

               this.renderer.renderQueued(var1.getGraphics());
            }
         }
      }
   }

   public void addWayAndSave(String var1, BlockPos var2, String var3) {
      this.addWay(var1, var2, var3);
      this.save();
   }
}
