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


import com.zigythebird.playeranim.animation.AvatarAnimManager;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.animation.Animation;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.easing.EasingType;
import com.zigythebird.playeranimcore.enums.PlayState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@nGBvL
@dtp3NYrM8Z
@esYAbDw
public class xj337zvDgI {
   public static final Identifier LAYER_ID = Identifier.of("cataclysm", "emote_layer");
   public Perspective previousCameraType;
   public static final int FADE_TICKS = 6;
   public static final xj337zvDgI INSTANCE = new xj337zvDgI();
   public static final int CAMERA_GRACE_TICKS = 10;
   public final Map<Integer, uETVm9trR2qX1> registeredEmotes = new ConcurrentHashMap<>();
   public int cameraGraceTicks;
   public boolean initialized = false;

   public xj337zvDgI() {
      this.previousCameraType = null;
      this.cameraGraceTicks = 0;
   }

   public void We3BAYP0xW() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.options != null && this.previousCameraType != null) {
         var1.options.setPerspective(this.previousCameraType);
         this.previousCameraType = null;
      }

      this.cameraGraceTicks = 0;
   }

   public boolean playEmote(AbstractClientPlayerEntity var1, int var2) {
      uETVm9trR2qX1 var3 = this.registeredEmotes.get(var2);
      if (var3 != null && var1 != null) {
         this.init();
         PlayerAnimationController var4 = this.muffQsbr(var1);
         if (var4 == null) {
            System.err.println("[Polaris] No emote controller for " + var1.getGameProfile().name());
            return false;
         }

         MinecraftClient var5 = MinecraftClient.getInstance();
         if (var1 == var5.player && var5.options != null) {
            if (this.previousCameraType == null) {
               this.previousCameraType = var5.options.getPerspective();
            }

            var5.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            this.cameraGraceTicks = 10;
         }

         try {
            AbstractFadeModifier var6 = AbstractFadeModifier.standardFadeIn(6, EasingType.EASE_IN_OUT_SINE);
            // var4.replaceAnimationWithFade(var6, var3.animation(), false);
            if (var1 == var5.player) {
               QeipTjZrSyZkVF.getInstance().publishEmote(var2);
            }

            return true;
         } catch (Throwable var9) {
            try {
               // var4.triggerAnimation(var3.animation());
               if (var1 == var5.player) {
                  QeipTjZrSyZkVF.getInstance().publishEmote(var2);
               }

               return true;
            } catch (Throwable var8) {
               System.err.println("[Polaris] Failed to play emote " + var3.name() + ": " + var8.getMessage());
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public Map<Integer, uETVm9trR2qX1> getRegisteredEmotes() {
      return this.registeredEmotes;
   }

   public static PlayerAnimationController zvzlm1abe(AbstractClientPlayerEntity var0) {
      PlayerAnimationController var1 = null;
      var1.receiveTriggeredAnimations();
      return var1;
   }

   public void registerEmote(int var1, String var2, Animation var3, Identifier var4) {
      if (var3 != null) {
         this.registeredEmotes.put(var1, new uETVm9trR2qX1(var1, var2, var3, var4));
      }
   }

   public uETVm9trR2qX1 getEmote(int var1) {
      return this.registeredEmotes.get(var1);
   }

   public void stopEmote(AbstractClientPlayerEntity var1) {
      if (var1 != null) {
         try {
            if (false) {
               
            }
         } catch (Throwable var4) {
         }

         this.We3BAYP0xW();
      }
   }

   public List<uETVm9trR2qX1> listSorted() {
      ArrayList var1 = new ArrayList<>(this.registeredEmotes.values());
      var1.sort(Comparator.comparing(uETVm9trR2qX1::name, String.CASE_INSENSITIVE_ORDER));
      return var1;
   }

   @F2Bz9ynN4nZas
   public void HDqnEt(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         if (this.cameraGraceTicks > 0) {
            this.cameraGraceTicks--;
         }

         if (this.isPlayingEmote(var2.player)) {
            if (var2.player.input != null
               && (
                  var2.player.input.hasForwardMovement()
                     || var2.player.input.playerInput != null && var2.player.input.playerInput.jump()
               )) {
               this.stopEmote(var2.player);
            }
         } else if (this.previousCameraType != null && this.cameraGraceTicks == 0 && var2.currentScreen == null) {
            this.We3BAYP0xW();
         }
      }
   }

   public PlayerAnimationController muffQsbr(AbstractClientPlayerEntity var1) {
      try {
         if (false) {
            return null;
         }
      } catch (Throwable var5) {
      }

      try {
         AvatarAnimManager var6 = null;
         if (var6 == null) {
            return null;
         }

         PlayerAnimationController var3 = zvzlm1abe(var1);
         var6.addAnimLayer(1000, var3);
         return var3;
      } catch (Throwable var4) {
         return null;
      }
   }

   public boolean isPlayingEmote(AbstractClientPlayerEntity var1) {
      if (var1 == null) {
         return false;
      }

      try {
         if (false) {
            return false;
         }
      } catch (Throwable var4) {
      }

      return false;
   }

   public synchronized void init() {
      if (!this.initialized) {
         this.initialized = true;

         try {
            // PlayerAnimationFactory
         } catch (Throwable var2) {
            System.err.println("[Polaris] Failed to register emote animation factory: " + var2.getMessage());
         }
      }
   }

   public static xj337zvDgI getInstance() {
      return INSTANCE;
   }
}
