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


import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;

@SRt3sbY
@esYAbDw
@Ml5nP
@VaQXV
@dtp3NYrM8Z
public final class lMQHfyHpceN extends kmuTHKFfuPhF implements MinecraftInstance {
   public lMQHfyHpceN() {
      super("way", "Управление точками", "waypoint", "wp");
   }

   @Override
   public void execute(String var1, String[] var2) {
      if (mc.player == null) {
         this.logDirect("Игрок недоступен.", Formatting.RED);
      } else {
         iNFpPvtklMy var3 = iNFpPvtklMy.getInstance();
         String var4 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "list";
         switch (var4) {
            case "add":
               this.IjykxI(var3, var2);
               break;
            case "remove":
            case "del":
            case "delete":
               this.LihDCtMXVUMa(var3, var2);
               break;
            case "clear":
               this.s8qqO8BXmcb(var3);
               break;
            case "clearall":
               int var7 = var3.size();
               var3.clearListAndSave();
               this.logDirect("Удалены все точки: " + var7, Formatting.GREEN);
               break;
            case "list":
               this.ODDNjcEGDMBk(var3);
               break;
            default:
               this.logDirect("Использование: .way add/remove/list/clear/clearall");
         }
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Управляет серверными точками.",
         "Использование:",
         "> way add <название> [x y z]",
         "> way remove <название>",
         "> way list",
         "> way clear"
      );
   }

   public void IjykxI(iNFpPvtklMy var1, String[] var2) {
      if (var2.length < 2) {
         this.logDirect(
            "Использование: .way add <название> [x y z]", Formatting.RED
         );
      } else if (var2.length != 2 && var2.length != 5) {
         this.logDirect(
            "Координаты указываются полностью: x y z.", Formatting.RED
         );
      } else {
         String var3 = var1.getCurrentServer();
         if (var3.isBlank()) {
            this.logDirect(
               "Точку можно поставить только на сервере.",
               Formatting.RED
            );
         } else {
            String var4 = var2[1];
            if (var1.hasWay(var4, var3)) {
               this.logDirect(
                  BtnmU3az.yHMgbTClyfeK(
                     "rmgXSeWaGgSa1WGTAxCoZLsuLeenFiukys/FYr+JeZ7II4RGjtT/snKH6CkjpikuknzGThYf/ESNDuqtAt/98kRWqK21MDh9n7P/ucg4ST/QtLjj9iiArLzQnKqq"
                  ),
                  Formatting.RED
               );
            } else {
               BlockPos var5 = mc.player.getBlockPos();
               if (var2.length == 5) {
                  try {
                     var5 = new BlockPos(Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), Integer.parseInt(var2[4]));
                  } catch (NumberFormatException var7) {
                     this.logDirect("Неверные координаты.", Formatting.RED);
                     return;
                  }
               }

               var1.addWayAndSave(var4, var5, var3);
               this.logDirect(
                  "Точка " + var4 + " добавлена: " + var5.getX() + " " + var5.getY() + " " + var5.getZ(), Formatting.GREEN
               );
            }
         }
      }
   }

   public void ODDNjcEGDMBk(iNFpPvtklMy var1) {
      String var2 = var1.getCurrentServer();
      if (var2.isBlank()) {
         this.logDirect("Точки доступны только на сервере.", Formatting.RED);
      } else {
         List var3 = var1.getWaysForServer(var2);
         if (var3.isEmpty()) {
            this.logDirect("На этом сервере точек нет.", Formatting.RED);
         } else {
            for (dA6MGdHTJSPY var5 : (java.util.Collection<dA6MGdHTJSPY>)(java.util.Collection<?>)var3) {
               BlockPos var6 = var5.pos();
               this.logDirect("В§f" + var5.name() + " В§8[" + var6.getX() + " " + var6.getY() + " " + var6.getZ() + "]");
            }
         }
      }
   }

   public boolean qJrv7kqBm(String var1) {
      return var1.equals("remove") || var1.equals("del") || var1.equals("delete");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      iNFpPvtklMy var3 = iNFpPvtklMy.getInstance();
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("add", "remove", "list", "clear", "clearall").sortAlphabetically().filterPrefix(var2[0]).stream();
      } else {
         String var4 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
         if (var2.length == 2 && var4.equals("add")) {
            return new QLxnIOx8BzvFiNoC().append("Название").filterPrefix(var2[1]).stream();
         } else if (var2.length == 2 && this.qJrv7kqBm(var4)) {
            return new QLxnIOx8BzvFiNoC().append(var3.getWayNamesForServer(var3.getCurrentServer()).toArray(new String[0])).filterPrefix(var2[1]).stream();
         } else {
            return var4.equals("add") && var2.length >= 3 && var2.length <= 5 ? this.umsh8hMe(var2.length, var2[var2.length - 1]) : Stream.empty();
         }
      }
   }

   public void s8qqO8BXmcb(iNFpPvtklMy var1) {
      String var2 = var1.getCurrentServer();
      if (var2.isBlank()) {
         this.logDirect("Точки доступны только на сервере.", Formatting.RED);
      } else {
         int var3 = var1.clearServerAndSave(var2);
         this.logDirect("Удалено точек на этом сервере: " + var3, Formatting.GREEN);
      }
   }

   public void LihDCtMXVUMa(iNFpPvtklMy var1, String[] var2) {
      if (var2.length < 2) {
         this.logDirect("Использование: .way remove <название>", Formatting.RED);
      } else {
         String var3 = var1.getCurrentServer();
         if (var3.isBlank()) {
            this.logDirect(
               "Точки доступны только на сервере.", Formatting.RED
            );
         } else {
            String var4 = var2[1];
            if (!var1.hasWay(var4, var3)) {
               this.logDirect(
                  "Такой точки на этом сервере нет.", Formatting.RED
               );
            } else {
               var1.deleteWayAndSave(var4, var3);
               this.logDirect("Точка " + var4 + " удалена.", Formatting.GREEN);
            }
         }
      }
   }

   public Stream<String> umsh8hMe(int var1, String var2) {
      QLxnIOx8BzvFiNoC var3 = new QLxnIOx8BzvFiNoC();
      BlockPos var4 = mc.player == null ? BlockPos.ORIGIN : mc.player.getBlockPos();
      if (var1 == 3) {
         var3.append(String.valueOf(var4.getX()), "x");
      } else if (var1 == 4) {
         var3.append(String.valueOf(var4.getY()), "y");
      } else if (var1 == 5) {
         var3.append(String.valueOf(var4.getZ()), "z");
      }

      return var3.filterPrefix(var2).stream();
   }
}
