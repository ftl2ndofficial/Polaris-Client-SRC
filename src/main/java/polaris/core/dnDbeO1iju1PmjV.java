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


import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.util.Window;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.AbstractCommandBlockScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.StructureBlockScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.util.InputUtil.Key;
import org.lwjgl.glfw.GLFW;

@Ml5nP
public final class dnDbeO1iju1PmjV implements MinecraftInstance {
   public static final eiWpOwQC0R5ish4 script = new eiWpOwQC0R5ish4();
   public static final Queue<Runnable> TASK_QUEUE = new ConcurrentLinkedQueue<>();
   public static boolean canMove = true;
   public static final eiWpOwQC0R5ish4 postScript = new eiWpOwQC0R5ish4();
   public static final int CLOSE_SPRINT_DELAY_TICKS = 0;
   public static final int CLOSE_PACKET_DELAY_TICKS = 0;
   public static final int CLOSE_RESTORE_TICKS = 0;

   public dnDbeO1iju1PmjV() {
   }

   public static boolean WnRwozJL(KeyBinding var0) {
      if (mc.getWindow() == null) {
         return false;
      }

      Key var1 = InputUtil.fromTranslationKey(var0.getBoundKeyTranslationKey());
      Window var2 = mc.getWindow();
      long var3 = var2.getHandle();

      return switch (var1.getCategory()) {
         case KEYSYM -> InputUtil.isKeyPressed(var2, var1.getCode());
         case MOUSE -> GLFW.glfwGetMouseButton(var3, var1.getCode()) == 1;
         default -> false;
      };
   }

   public static void tick() {
      script.update();
      postScript.update();
      xAMMaal5bV.updateSwapAndUseScript();
      if (script.isFinished() && postScript.isFinished() && !TASK_QUEUE.isEmpty()) {
         Runnable var0 = TASK_QUEUE.poll();
         if (var0 != null) {
            addTask(var0);
         }
      }
   }

   public static void postMotion() {
      postScript.update();
   }

   public static void enableMoveKeys() {
      eiWpOwQC0R5ish4 var0 = postScript.cleanup().addTickStep(0, new cMZgncQn6HzkXJaQ() {
         @Override
         public void perform() {
            dnDbeO1iju1PmjV.unPressMoveKeys();
         }
      });
      if (TASK_QUEUE.isEmpty()) {
         var0.addTickStep(0, new cMZgncQn6HzkXJaQ() {
            @Override
            public void perform() {
               dnDbeO1iju1PmjV.snajDM5hmu8v();
            }
         }).addTickStep(0, new cMZgncQn6HzkXJaQ() {
            @Override
            public void perform() {
               xAMMaal5bV.closeScreen(true);
            }
         }).addTickStep(0, new cMZgncQn6HzkXJaQ() {
            @Override
            public void perform() {
               dnDbeO1iju1PmjV.MgycQti();
            }
         });
      } else {
         var0.addTickStep(0, new cMZgncQn6HzkXJaQ() {
            @Override
            public void perform() {
               dnDbeO1iju1PmjV.MgycQti();
            }
         });
      }
   }

   public static boolean shouldSkipExecution() {
      if (mc.currentScreen == null) {
         return false;
      } else {
         return !(mc.currentScreen instanceof ChatScreen)
               && !(mc.currentScreen instanceof SignEditScreen)
               && !(mc.currentScreen instanceof AnvilScreen)
               && !(mc.currentScreen instanceof AbstractCommandBlockScreen)
               && !(mc.currentScreen instanceof StructureBlockScreen)
            ? !"HolyWorld".equals(cXeHCT()) || !(mc.currentScreen instanceof GenericContainerScreen)
            : false;
      }
   }

   public static String cXeHCT() {
      InventoryMoveModule var0 = InventoryMoveModule.getInstance();
      return var0 != null && var0.isEnabled() ? Hnsgvd5R4jGW(var0.getSelectedMode()) : "Normal";
   }

   public static void unPressMoveKeys() {
      if (mc.options != null) {
         for (KeyBinding var1 : Hg6CHRp()) {
            var1.setPressed(false);
         }

         afXaSz();
      }
   }

   public static void MgycQti() {
      canMove = true;
      updateMoveKeys();
      GNahxuvQvBAc();
   }

   public static void snajDM5hmu8v() {
      afXaSz();
      if (mc.player != null) {
         mc.player.setSprinting(false);
      }
   }

   public static void disableMoveKeys() {
      canMove = false;
      postScript.cleanup();
      unPressMoveKeys();
   }

   public static void update() {
      tick();
   }

   public static void reset() {
      script.cleanup();
      postScript.cleanup();
      TASK_QUEUE.clear();
      canMove = true;
      updateMoveKeys();
      GNahxuvQvBAc();
   }

   public static boolean isIdle() {
      return script.isFinished() && postScript.isFinished() && TASK_QUEUE.isEmpty();
   }

   public static void addTask(Runnable var0) {
      if (var0 != null) {
         if (script.isFinished() && postScript.isFinished()) {
            switch (cXeHCT()) {
               case "FunTime":
                  script.cleanup().addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.disableMoveKeys();
                     }
                  }).addStep(1, new J9TxhWbhakgFaz(var0)).addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.enableMoveKeys();
                     }
                  });
                  break;
               case "SpookyTime":
                  script.cleanup().addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.disableMoveKeys();
                     }
                  }).addStep(0, new J9TxhWbhakgFaz(var0)).addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.enableMoveKeys();
                     }
                  });
                  break;
               case "HolyWorld":
                  script.cleanup().addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.disableMoveKeys();
                     }
                  }).addStep(0, new J9TxhWbhakgFaz(var0)).addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.enableMoveKeys();
                     }
                  });
                  break;
               case "CopyTime":
                  script.cleanup().addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.disableMoveKeys();
                     }
                  }).addStep(0, new J9TxhWbhakgFaz(var0)).addStep(0, new cMZgncQn6HzkXJaQ() {
                     @Override
                     public void perform() {
                        dnDbeO1iju1PmjV.enableMoveKeys();
                     }
                  });
                  break;
               case "ReallyWorld":
               case "Normal":
                  var0.run();
                  break;
               default:
                  var0.run();
            }
         } else {
            TASK_QUEUE.offer(var0);
         }
      }
   }

   public static boolean isMovementAllowed() {
      return canMove;
   }

   public static void input(DgEtuYpTZlq var0) {
      if (var0 != null) {
         InventoryMoveModule var1 = InventoryMoveModule.getInstance();
         if (var1 != null && var1.isEnabled() && var1.shouldSuppressSprintInput()) {
            var0.setSprinting(false);
         }

         if (!canMove) {
            var0.setDirectionalLow(false, false, false, false);
            var0.setJumping(false);
            var0.setSprinting(false);
         }
      }
   }

   public static void GNahxuvQvBAc() {
      if (mc.options != null && mc.getWindow() != null) {
         mc.options.sprintKey.setPressed(WnRwozJL(mc.options.sprintKey));
      }
   }

   public static void updateMoveKeys() {
      if (mc.options != null && mc.getWindow() != null) {
         for (KeyBinding var1 : Hg6CHRp()) {
            var1.setPressed(WnRwozJL(var1));
         }
      }
   }

   public static String Hnsgvd5R4jGW(String var0) {
      if (var0 == null) {
         return "Normal";
      }

      return switch (var0) {
         case "ФанТайм", "Фантайм" -> "FunTime";
         case "СпукиТайм" -> "SpookyTime";
         case "ХолиВорлд" -> "HolyWorld";
         case "РиллиВорлд" -> "ReallyWorld";
         case "КопиТайм" -> "CopyTime";
         default -> var0;
      };
   }

   public static void afXaSz() {
      if (mc.options != null) {
         mc.options.sprintKey.setPressed(false);
      }
   }

   public static List<KeyBinding> Hg6CHRp() {
      return List.of(
         mc.options.forwardKey,
         mc.options.backKey,
         mc.options.leftKey,
         mc.options.rightKey,
         mc.options.jumpKey,
         mc.options.sprintKey
      );
   }
}
