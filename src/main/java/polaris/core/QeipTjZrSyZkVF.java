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
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;

@VaQXV
public final class QeipTjZrSyZkVF {
   public static final QeipTjZrSyZkVF INSTANCE = new QeipTjZrSyZkVF();
   public String lastServerId;
   public long nextReconnectAttemptMs;
   public static final long RECONNECT_INTERVAL_MS = 10000L;
   public long nextBroadcastMs;
   public final Map<String, UUID> uuidByName;
   public static final String EMOTE_PREFIX = "__emote__:";
   public static final String PACKET_TYPE = "play_emotion";
   public volatile String status;
   public static final long STATE_TIMEOUT_MS = 35000L;
   public String lastSentFingerprint;
   public static final long PRESENCE_INTERVAL_MS = 20000L;
   public static final long BROADCAST_INTERVAL_MS = 5000L;
   public static final String PRESENCE_MARKER = "__presence__";
   public iDKQjTNzYF4yReo syncClient;
   public final List<Runnable> mainThreadQueue;
   public static final String COSMETICS_PREFIX = "__cosmetics__:";
   public final Map<UUID, HMcS3Zwx6ohujx> remoteStates = new ConcurrentHashMap<>();
   public long nextPresenceMs;
   public boolean wasConnected;

   public QeipTjZrSyZkVF() {
      this.uuidByName = new ConcurrentHashMap<>();
      this.mainThreadQueue = Collections.synchronizedList(new ArrayList<>());
      this.lastServerId = "";
      this.lastSentFingerprint = "";
      this.status = "idle";
   }

   public static Set<Integer> L89HS1BdcL() {
      LinkedHashSet var0 = new LinkedHashSet();

      for (Sw4DPrJGq22pEVn4y var2 : vvriqliQmVYCivLw.getInstance().getAllCosmetics().values()) {
         if (var2.isEquipped()) {
            var0.add(var2.getId());
         }
      }

      return var0;
   }

   public void disconnect() {
      this.EZwB6PX();
      this.FjtH8pxFw();
      this.status = "idle";
   }

   public void MiMunJc5(String var1) {
      try {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (!var2.has("type") || !"play_emotion".equals(var2.get("type").getAsString())) {
            return;
         }

         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3.player == null || var3.world == null) {
            return;
         }

         String var4 = getCurrentServerId(var3);
         if (!var2.has("serverId") || !var4.equals(var2.get("serverId").getAsString())) {
            return;
         }

         if (!var2.has("playerUuid") || !var2.has("emotion")) {
            return;
         }

         UUID var5 = UUID.fromString(var2.get("playerUuid").getAsString());
         if (var5.equals(var3.player.getUuid())) {
            return;
         }

         String var6 = var2.has("playerName")
            ? var2.get("playerName").getAsString()
            : "Player";
         String var7 = var2.get("emotion").getAsString();
         long var8 = var2.has("startedAt")
            ? var2.get("startedAt").getAsLong()
            : System.currentTimeMillis();
         if ("__presence__".equals(var7) || var7.startsWith("__cosmetics__:")) {
            this.ZTUQUBtk(var5, var6, var7, var2);
            return;
         }

         if (var7.startsWith("__emote__:")) {
            int var10 = URnlIUjWbs(var7, var2);
            if (var10 > 0) {
               this.q57TZMeXfIYy(var5, var6, PAHjvx3(var2, this.remoteStates.get(var5)), var10, var8);
               this.qECfxKzUeJCE(() -> {});
            }
         }
      } catch (Exception var11) {
      }
   }

   public Set<Integer> ORopxAaSAqw2(String var1, JsonObject var2) {
      if (var1 != null && var1.startsWith("__cosmetics__:")) {
         try {
            String var3 = var1.substring("__cosmetics__:".length());
            String var4 = new String(Base64.getUrlDecoder().decode(var3), StandardCharsets.UTF_8);
            JsonObject var5 = JsonParser.parseString(var4).getAsJsonObject();
            return SrzRSE6o(var5);
         } catch (Exception var6) {
         }
      }

      return PAHjvx3(var2, null);
   }

   public static AbstractClientPlayerEntity rAmKdGy(String var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var0 != null) {
         for (AbstractClientPlayerEntity var3 : var1.world.getPlayers()) {
            if (var0.equalsIgnoreCase(var3.getGameProfile().name())) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public Set<Integer> getRemoteCosmeticsByName(String var1) {
      if (var1 != null && !var1.isBlank()) {
         UUID var2 = this.uuidByName.get(var1.trim().toLowerCase(Locale.ROOT));
         if (var2 == null) {
            return Set.of();
         }

         HMcS3Zwx6ohujx var3 = this.remoteStates.get(var2);
         return var3 == null ? Set.of() : var3.cosmetics();
      } else {
         return Set.of();
      }
   }

   public void qECfxKzUeJCE(Runnable var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.isOnThread()) {
         var1.run();
      } else {
         this.mainThreadQueue.add(var1);
      }
   }

   public void q57TZMeXfIYy(UUID var1, String var2, Set<Integer> var3, int var4, long var5) {
      this.remoteStates.put(var1, new HMcS3Zwx6ohujx(Set.copyOf(var3), var4, var5, System.currentTimeMillis(), var2));
      if (var2 != null && !var2.isBlank()) {
         this.uuidByName.put(var2.trim().toLowerCase(Locale.ROOT), var1);
      }
   }

   public boolean isReady() {
      return this.isSyncConnected();
   }

   public void UNG0weZYSqe() {
      ArrayList var1;
      synchronized (this.mainThreadQueue) {
         if (this.mainThreadQueue.isEmpty()) {
            return;
         }

         var1 = new ArrayList<>(this.mainThreadQueue);
         this.mainThreadQueue.clear();
      }

      for (Runnable var3 : (List<Runnable>)(List<?>)var1) {
         try {
            var3.run();
         } catch (Throwable var5) {
         }
      }
   }

   public int peerCount() {
      return this.remoteStates.size();
   }

   public void publishEmote(int var1) {
      if (var1 > 0) {
         long var2 = System.currentTimeMillis();
         this.sendRelayPacket("__emote__:" + var1, var2, var1x -> {
            var1x.addProperty("emote", var1);
            var1x.add("cosmetics", BBnqNIFTW(L89HS1BdcL()));
         });
      }
   }

   @F2Bz9ynN4nZas
   public void ZziG5KXQ5f2Q(FKPigiXjLUwOf0 var1) {
      this.UNG0weZYSqe();
      MinecraftClient var2 = MinecraftClient.getInstance();
      xgK7SwyJrQdNAgg.load();
      if (!xgK7SwyJrQdNAgg.enabled()) {
         this.disconnect();
         this.status = "disabled";
      } else if (var2.player != null && var2.world != null) {
         this.t97iIeQo();
         String var3 = getCurrentServerId(var2);
         if (!Objects.equals(this.lastServerId, var3)) {
            this.remoteStates.clear();
            this.uuidByName.clear();
            this.lastServerId = var3;
            this.nextBroadcastMs = 0L;
            this.lastSentFingerprint = "";
         }

         this.wnsxNGHOv();
         this.CAVZDXlauCSH();
         this.ItNyFmpN6r(false);
      } else {
         this.FjtH8pxFw();
         this.wasConnected = false;
      }
   }

   public static Set<Integer> PAHjvx3(JsonObject var0, HMcS3Zwx6ohujx var1) {
      if (var0.has("cosmetics") && var0.get("cosmetics").isJsonArray()) {
         return SrzRSE6o(var0);
      } else {
         return var1 != null ? var1.cosmetics() : Set.of();
      }
   }

   public static QeipTjZrSyZkVF getInstance() {
      return INSTANCE;
   }

   public static String JsWLBAD(Set<Integer> var0) {
      ArrayList var1 = new ArrayList(var0);
      Collections.sort(var1);
      return var1.toString();
   }

   public static int URnlIUjWbs(String var0, JsonObject var1) {
      if (var1.has("emote")) {
         int var2 = var1.get("emote").getAsInt();
         if (var2 > 0) {
            return var2;
         }
      }

      try {
         return Integer.parseInt(var0.substring("__emote__:".length()).trim());
      } catch (Exception var3) {
         return 0;
      }
   }

   public static Set<Integer> SrzRSE6o(JsonObject var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      if (var0.has("cosmetics") && var0.get("cosmetics").isJsonArray()) {
         for (JsonElement var3 : var0.getAsJsonArray("cosmetics")) {
            if (var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isNumber()) {
               int var4 = var3.getAsInt();
               if (var4 > 0) {
                  var1.add(var4);
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public String status() {
      return this.status;
   }

   public void CAVZDXlauCSH() {
      long var1 = System.currentTimeMillis();
      if (var1 >= this.nextPresenceMs) {
         this.nextPresenceMs = var1 + 20000L;
         this.sendRelayPacket("__presence__", var1, var0 -> var0.add("cosmetics", BBnqNIFTW(L89HS1BdcL())));
      }
   }

   public static JsonArray BBnqNIFTW(Set<Integer> var0) {
      JsonArray var1 = new JsonArray();

      for (Integer var3 : var0) {
         var1.add(var3);
      }

      return var1;
   }

   public static AbstractClientPlayerEntity ROV7G3rYtO(UUID var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var0 != null) {
         for (AbstractClientPlayerEntity var3 : var1.world.getPlayers()) {
            if (var3.getUuid().equals(var0)) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public String connectedRoom() {
      return this.lastServerId;
   }

   public static String LwKH0edJ(Set<Integer> var0) {
      JsonObject var1 = new JsonObject();
      var1.add("cosmetics", BBnqNIFTW(var0));
      String var2 = Base64.getUrlEncoder().withoutPadding().encodeToString(var1.toString().getBytes(StandardCharsets.UTF_8));
      return "__cosmetics__:" + var2;
   }

   public void FjtH8pxFw() {
      this.remoteStates.clear();
      this.uuidByName.clear();
      this.lastServerId = "";
      this.nextBroadcastMs = 0L;
      this.lastSentFingerprint = "";
   }

   public void ZTUQUBtk(UUID var1, String var2, String var3, JsonObject var4) {
      Set var5 = this.ORopxAaSAqw2(var3, var4);
      HMcS3Zwx6ohujx var6 = this.remoteStates.get(var1);
      int var7 = var6 != null ? var6.emote() : 0;
      long var8 = var6 != null ? var6.emoteAt() : 0L;
      if (var4.has("emote")) {
         int var10 = var4.get("emote").getAsInt();
         if (var10 > 0) {
            var7 = var10;
            var8 = System.currentTimeMillis();
         } else {
            var7 = 0;
            var8 = 0L;
         }
      }

      this.q57TZMeXfIYy(var1, var2, var5, var7, var8);
   }

   public static String getCurrentServerId(MinecraftClient var0) {
      try {
         if (var0.isIntegratedServerRunning()) {
            IntegratedServer var8 = var0.getServer();
            if (var8 != null) {
               try {
                  return "singleplayer:" + var8.getSaveProperties().getLevelName();
               } catch (Throwable var5) {
                  return "singleplayer";
               }
            }

            return "singleplayer";
         }
      } catch (Throwable var6) {
      }

      try {
         ServerInfo var1 = var0.getCurrentServerEntry();
         if (var1 != null && var1.address != null && !var1.address.isBlank()) {
            return normalizeServerId(var1.address);
         }
      } catch (Throwable var4) {
      }

      try {
         ClientPlayNetworkHandler var7 = var0.getNetworkHandler();
         if (var7 != null && var7.getConnection() != null) {
            String var2 = String.valueOf(var7.getConnection().getAddress());
            if (var2 != null && !var2.isBlank() && !"null".equals(var2)) {
               return normalizeServerId(var2);
            }
         }
      } catch (Throwable var3) {
      }

      return "unknown";
   }

   public void ItNyFmpN6r(boolean var1) {
      if (!this.isSyncConnected()) {
         this.wasConnected = false;
      } else {
         Set var2 = L89HS1BdcL();
         String var3 = JsWLBAD(var2);
         long var4 = System.currentTimeMillis();
         boolean var6 = !var3.equals(this.lastSentFingerprint);
         boolean var7 = !this.wasConnected;
         boolean var8 = var4 >= this.nextBroadcastMs;
         if (!var1 && !var6 && !var7 && !var8) {
            this.wasConnected = true;
         } else {
            boolean var9 = this.sendRelayPacket(LwKH0edJ(var2), var4, var1x -> {
               var1x.add("cosmetics", BBnqNIFTW(var2));
               var1x.addProperty("emote", 0);
            });
            if (!var9) {
               this.wasConnected = false;
               this.status = "send_failed";
            } else {
               this.lastSentFingerprint = var3;
               this.nextBroadcastMs = var4 + 5000L;
               this.wasConnected = true;
               this.status = "ready";
            }
         }
      }
   }

   public boolean isSyncConnected() {
      return this.syncClient != null && this.syncClient.isOpen();
   }

   public boolean sendRelayPacket(String var1, long var2, Consumer<JsonObject> var4) {
      if (!this.isSyncConnected()) {
         return false;
      }

      MinecraftClient var5 = MinecraftClient.getInstance();
      ClientPlayerEntity var6 = var5.player;
      if (var6 == null) {
         return false;
      }

      JsonObject var7 = new JsonObject();
      var7.addProperty("type", "play_emotion");
      var7.addProperty("playerUuid", var6.getUuid().toString());
      var7.addProperty("playerName", var6.getGameProfile().name());
      var7.addProperty("emotion", var1);
      var7.addProperty("startedAt", var2);
      var7.addProperty("serverId", getCurrentServerId(var5));
      if (var4 != null) {
         var4.accept(var7);
      }

      try {
         this.syncClient.send(var7.toString());
         return true;
      } catch (Exception var9) {
         System.err.println("[PolarisSync] send failed: " + var9.getMessage());
         return false;
      }
   }

   public static String normalizeServerId(String var0) {
      if (var0 == null) {
         return "unknown";
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      if (var1.startsWith("/")) {
         var1 = var1.substring(1);
      }

      if (var1.endsWith(":25565")) {
         var1 = var1.substring(0, var1.length() - 6);
      }

      return var1.isEmpty() ? "unknown" : var1;
   }

   public void EZwB6PX() {
      if (this.syncClient != null) {
         try {
            this.syncClient.close();
         } catch (Exception var2) {
         }

         this.syncClient = null;
      }

      this.wasConnected = false;
   }

   public Set<Integer> getRemoteCosmetics(UUID var1) {
      if (var1 == null) {
         return Set.of();
      }

      HMcS3Zwx6ohujx var2 = this.remoteStates.get(var1);
      if (var2 != null) {
         return var2.cosmetics();
      }

      AbstractClientPlayerEntity var3 = ROV7G3rYtO(var1);
      return var3 != null ? this.getRemoteCosmeticsByName(var3.getGameProfile().name()) : Set.of();
   }

   public void publishEquippedNow() {
      this.lastSentFingerprint = "";
      this.nextBroadcastMs = 0L;
      this.ItNyFmpN6r(true);
   }

   public void wnsxNGHOv() {
      long var1 = System.currentTimeMillis() - 35000L;
      this.remoteStates.entrySet().removeIf(var3 -> {
         if (var3.getValue().updatedAt() < var1) {
            String var4 = var3.getValue().name();
            if (var4 != null) {
               this.uuidByName.remove(var4.trim().toLowerCase(Locale.ROOT));
            }

            return true;
         } else {
            return false;
         }
      });
   }

   public void t97iIeQo() {
      if (this.syncClient == null || !this.syncClient.isOpen() && !this.syncClient.isConnectingState()) {
         long var1 = System.currentTimeMillis();
         if (var1 >= this.nextReconnectAttemptMs) {
            this.nextReconnectAttemptMs = var1 + 10000L;
            String var3 = xgK7SwyJrQdNAgg.resolveWsUrl();
            if (var3.isEmpty()) {
               this.status = "no_url";
            } else {
               try {
                  this.EZwB6PX();
                  this.status = "connecting";
                  this.syncClient = new iDKQjTNzYF4yReo(URI.create(var3), this::MiMunJc5);
                  this.syncClient.connect();
               } catch (Exception var5) {
                  this.status = "connect_error";
                  System.err.println("[PolarisSync] connect failed: " + var5.getMessage());
               }
            }
         }
      } else {
         if (this.syncClient.isOpen()) {
            this.status = "ready";
         } else {
            this.status = "connecting";
         }
      }
   }
}
