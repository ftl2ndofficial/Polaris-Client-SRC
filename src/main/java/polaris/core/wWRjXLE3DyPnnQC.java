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


import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;

@Ml5nP
@nGBvL
@dtp3NYrM8Z
@SRt3sbY
public final class wWRjXLE3DyPnnQC {
   public static GpuBuffer buffer;

   public wWRjXLE3DyPnnQC() {
   }

   public static GpuBuffer getOrCreate() {
      GpuDevice var0 = RenderSystem.tryGetDevice();
      if (var0 == null) {
         return null;
      }

      if (buffer != null && !buffer.isClosed()) {
         return buffer;
      }

      ByteBuffer var1 = ByteBuffer.allocateDirect(4);
      var1.putInt(0);
      var1.flip();
      buffer = var0.createBuffer(() -> "cataclysm:fullscreen_quad_dummy", 32, var1);
      return buffer;
   }

   public static void close() {
      if (buffer != null) {
         buffer.close();
         buffer = null;
      }
   }
}
