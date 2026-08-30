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


import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@VaQXV
@SRt3sbY
@Ml5nP
public class TbqiMNfauA {
   public Vec3d cameraPos;
   public Matrix4f projection;
   public Matrix3f viewRotation;
   public float screenWidth;
   public float screenHeight;
   public float tickDelta;
   public Vector3f[] corners;
   public Vector3f pointScratch;
   public Vector3f clipScratch;
   public Vector4f clipScratch4;
   public double[] bounds;

   public TbqiMNfauA(Vec3d cameraPos, Matrix4f projection, Matrix3f viewRotation, float screenWidth, float screenHeight, float tickDelta, Vector3f[] corners, Vector3f pointScratch, Vector3f clipScratch, Vector4f clipScratch4, double[] bounds) {
      this.cameraPos = cameraPos;
      this.projection = projection;
      this.viewRotation = viewRotation;
      this.screenWidth = screenWidth;
      this.screenHeight = screenHeight;
      this.tickDelta = tickDelta;
      this.corners = corners;
      this.pointScratch = pointScratch;
      this.clipScratch = clipScratch;
      this.clipScratch4 = clipScratch4;
      this.bounds = bounds;
   }
   public TbqiMNfauA() {}

   public Vec3d cameraPos() { return this.cameraPos; }
   public Matrix4f projection() { return this.projection; }
   public Matrix3f viewRotation() { return this.viewRotation; }
   public float screenWidth() { return this.screenWidth; }
   public float screenHeight() { return this.screenHeight; }
   public float tickDelta() { return this.tickDelta; }
   public Vector3f[] corners() { return this.corners; }
   public Vector3f pointScratch() { return this.pointScratch; }
   public Vector3f clipScratch() { return this.clipScratch; }
   public Vector4f clipScratch4() { return this.clipScratch4; }
   public double[] bounds() { return this.bounds; }

}
