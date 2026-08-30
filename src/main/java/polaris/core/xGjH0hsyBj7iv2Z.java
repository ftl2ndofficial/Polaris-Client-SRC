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
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import org.joml.Matrix3f;
import org.joml.Vector3f;

@esYAbDw
@VaQXV
public final class xGjH0hsyBj7iv2Z extends Screen {
   public float camZoom;
   public AmgpzcF0Ecy viewportBounds;
   public boolean closing;
   public AtrwZBPNKrlzcqxj5A draggingSlider;
   public int activeTab;
   public double lastMouseX;
   public final OQaTyTlqxGKXBT lab = new OQaTyTlqxGKXBT();
   public String nameBuffer;
   public AmgpzcF0Ecy closeBtn;
   public static final float DESIGN_H = 440.0F;
   public float openAnim;
   public float camYaw;
   public boolean autoSpin;
   public final List<wAMVEvcvlAjKCe9R> buttons;
   public boolean editingName;
   public int selectedMeshIdx;
   public final List<AtrwZBPNKrlzcqxj5A> sliders;
   public float camPitch;
   public int connectVertex;
   public final qvmtB1xPwi store = qvmtB1xPwi.getInstance();
   public boolean isDraggingViewport;
   public int selectedVertex;
   public static final float DESIGN_W = 720.0F;
   public oBBsB1lerLZQQu currentMesh;
   public double lastMouseY;
   public final Screen parentScreen;
   public List<oBBsB1lerLZQQu> particleList = new ArrayList<>();
   public float spinAngle;

   public xGjH0hsyBj7iv2Z(Screen var1) {
      super(Text.literal("3D Particle Editor"));
      this.selectedMeshIdx = 0;
      this.activeTab = 0;
      this.selectedVertex = -1;
      this.connectVertex = -1;
      this.camYaw = 0.4F;
      this.camPitch = 0.3F;
      this.camZoom = 140.0F;
      this.isDraggingViewport = false;
      this.autoSpin = true;
      this.spinAngle = 0.0F;
      this.sliders = new ArrayList<>();
      this.buttons = new ArrayList<>();
      this.closeBtn = AmgpzcF0Ecy.ZERO;
      this.viewportBounds = AmgpzcF0Ecy.ZERO;
      this.draggingSlider = null;
      this.openAnim = 0.0F;
      this.closing = false;
      this.editingName = false;
      this.nameBuffer = "";
      this.parentScreen = var1;
      this.afqJkd2pf();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.viewportBounds.contains((float)var1, (float)var3)) {
         this.camZoom = MathHelper.clamp(this.camZoom + (float)var7 * 15.0F, 40.0F, 350.0F);
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   public static int NmXXf0OJCQv(int var0, int var1, int var2, int var3) {
      return ColorUtil.rgba(var0, var1, var2, var3);
   }

   public void EyJxteRZ(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      BpxMYuDT(
         "Выбранная точка: " + (this.selectedVertex >= 0 ? "T" + this.selectedVertex : "Нет"),
         var1,
         var2,
         9.0F * var5,
         var6
      );
      BpxMYuDT(
         "Цель линии: " + (this.connectVertex >= 0 ? "T" + this.connectVertex : "Нет"),
         var1 + this.lab.u(140.0F),
         var2,
         9.0F * var5,
         var7
      );
      float var9 = var2 + this.lab.u(16.0F);
      AmgpzcF0Ecy var10 = new AmgpzcF0Ecy(var1, var9, this.lab.u(80.0F), this.lab.u(16.0F));
      this.pVDzoMEqp(var10, NmXXf0OJCQv(60, 180, 110, 200), 4.0F * var5);
      spveVzQDbKOY("+ Точка", var10, 8.0F * var5, var6);
      this.buttons.add(new wAMVEvcvlAjKCe9R(var10, () -> {
         this.currentMesh.addVertex(0.0F, 0.0F, 0.0F);
         this.selectedVertex = this.currentMesh.getVertices().size() - 1;
      }));
      AmgpzcF0Ecy var11 = new AmgpzcF0Ecy(var1 + this.lab.u(86.0F), var9, this.lab.u(80.0F), this.lab.u(16.0F));
      this.pVDzoMEqp(var11, this.selectedVertex >= 0 ? NmXXf0OJCQv(220, 70, 80, 200) : NmXXf0OJCQv(255, 255, 255, 20), 4.0F * var5);
      spveVzQDbKOY("- Точка", var11, 8.0F * var5, var6);
      this.buttons.add(new wAMVEvcvlAjKCe9R(var11, () -> {
         if (this.selectedVertex >= 0) {
            this.currentMesh.removeVertex(this.selectedVertex);
            this.selectedVertex = -1;
            this.connectVertex = -1;
         }
      }));
      AmgpzcF0Ecy var12 = new AmgpzcF0Ecy(var1 + this.lab.u(172.0F), var9, this.lab.u(90.0F), this.lab.u(16.0F));
      boolean var13 = this.selectedVertex >= 0 && this.connectVertex >= 0 && this.selectedVertex != this.connectVertex;
      this.pVDzoMEqp(var12, var13 ? var8 : NmXXf0OJCQv(255, 255, 255, 20), 4.0F * var5);
      spveVzQDbKOY("+ Линия", var12, 8.0F * var5, var6);
      this.buttons.add(new wAMVEvcvlAjKCe9R(var12, () -> {
         if (var13) {
            this.currentMesh.addEdge(this.selectedVertex, this.connectVertex);
         }
      }));
      var9 += this.lab.u(24.0F);
      if (this.selectedVertex >= 0 && this.selectedVertex < this.currentMesh.getVertices().size()) {
         float[] var14 = this.currentMesh.getVertices().get(this.selectedVertex);
         this.PZdULB3S("Позиция X", var1, var9, var3, -2.0F, 2.0F, var14[0], var1x -> var14[0] = var1x);
         var9 += this.lab.u(22.0F);
         this.PZdULB3S("Позиция Y", var1, var9, var3, -2.0F, 2.0F, var14[1], var1x -> var14[1] = var1x);
         var9 += this.lab.u(22.0F);
         this.PZdULB3S("Позиция Z", var1, var9, var3, -2.0F, 2.0F, var14[2], var1x -> var14[2] = var1x);
         var9 += this.lab.u(26.0F);
      } else {
         BpxMYuDT(
            ZTQCLHvB4.Ad8xYtvuzagk(
               "Sb77RxSQSGhWJu8drPrVhKFdUxbDRwggm/zo0NZARagg0/yL6EJ5e8I+fFWVt+LpmVLx2k8n+QRm68VkLSFN2DqPruixQC1HTVM8+y51enRjM1SbtKxmYIQCyRdztjDvST3s3t1BZ8oSdWZfSL4Rm+IVt5xquw=="
            ),
            var1,
            var9 + this.lab.u(10.0F),
            7.5F * var5,
            var7
         );
         var9 += this.lab.u(40.0F);
      }

      BpxMYuDT("Список точек:", var1, var9, 8.0F * var5, var6);
      var9 += this.lab.u(12.0F);
      float var26 = var1;

      for (int var15 = 0; var15 < this.currentMesh.getVertices().size() && var15 < 24; var15++) {
         int var16 = var15;
         AmgpzcF0Ecy var17 = new AmgpzcF0Ecy(var26, var9, this.lab.u(32.0F), this.lab.u(16.0F));
         boolean var18 = this.selectedVertex == var16;
         boolean var19 = this.connectVertex == var16;
         int var20 = var18 ? NmXXf0OJCQv(255, 70, 80, 220) : (var19 ? NmXXf0OJCQv(255, 220, 80, 220) : NmXXf0OJCQv(255, 255, 255, 18));
         this.pVDzoMEqp(var17, var20, 3.0F * var5);
         spveVzQDbKOY("T" + var15, var17, 7.0F * var5, var6);
         this.buttons.add(new wAMVEvcvlAjKCe9R(var17, () -> {
            if (this.selectedVertex >= 0 && this.selectedVertex != var16) {
               this.connectVertex = var16;
            } else {
               this.selectedVertex = var16;
            }
         }));
         var26 += this.lab.u(36.0F);
         if (var26 + this.lab.u(32.0F) > var1 + var3) {
            var26 = var1;
            var9 += this.lab.u(20.0F);
         }
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.openAnim = MathHelper.clamp(this.openAnim + (this.closing ? -0.12F : 0.16F), 0.0F, 1.0F);
      if (this.closing && this.openAnim <= 0.02F) {
         MinecraftClient.getInstance().setScreen(this.parentScreen);
      } else {
         if (this.autoSpin) {
            this.spinAngle += var4 * 0.02F;
         }

         GuiRenderUtil.beginFrame(var1);
         this.lab.begin(720.0F, 440.0F, var2, var3);
         this.lab.drawShell(this.openAnim);
         this.sliders.clear();
         this.buttons.clear();
         float var5 = this.lab.s;
         int var6 = this.lab.text(Math.round(246.0F * this.openAnim));
         int var7 = NmXXf0OJCQv(150, 156, 168, Math.round(210.0F * this.openAnim));
         int var8 = this.lab.accent(Math.round(220.0F * this.openAnim));
         BpxMYuDT("Редактор 3D Партиклов", this.lab.px(14.0F), this.lab.py(14.0F), 13.0F * var5, var6);
         BpxMYuDT(
            "Партикл: "
               + this.currentMesh.getName()
               + "  ·  Точек: "
               + this.currentMesh.getVertices().size()
               + "  Линий: "
               + this.currentMesh.getEdges().size(),
            this.lab.px(14.0F),
            this.lab.py(28.0F),
            8.0F * var5,
            var7
         );
         this.closeBtn = new AmgpzcF0Ecy(this.lab.px(692.0F), this.lab.py(10.0F), this.lab.u(18.0F), this.lab.u(18.0F));
         this.pVDzoMEqp(
            this.closeBtn,
            this.closeBtn.contains(this.lab.mouseX, this.lab.mouseY) ? NmXXf0OJCQv(230, 70, 80, 230) : NmXXf0OJCQv(255, 255, 255, 18),
            5.0F * var5
         );
         spveVzQDbKOY("x", this.closeBtn, 9.0F * var5, var6);
         float var9 = this.lab.py(48.0F);
         float var10 = this.lab.h - this.lab.u(80.0F);
         float var11 = this.lab.u(320.0F);
         this.viewportBounds = new AmgpzcF0Ecy(this.lab.px(12.0F), var9, var11, var10);
         this.pVDzoMEqp(this.viewportBounds, NmXXf0OJCQv(12, 16, 24, 230), 8.0F * var5);
         this.NWGCxKv(this.viewportBounds, NmXXf0OJCQv(255, 255, 255, 24), 8.0F * var5);
         BpxMYuDT(
            "3D Просмотр (ЛКМ = Вращение, Колесико = Масштаб)",
            this.viewportBounds.x + this.lab.u(10.0F),
            this.viewportBounds.y + this.lab.u(10.0F),
            7.0F * var5,
            var7
         );
         AmgpzcF0Ecy var12 = new AmgpzcF0Ecy(
            this.viewportBounds.x + this.viewportBounds.w - this.lab.u(65.0F), this.viewportBounds.y + this.lab.u(6.0F), this.lab.u(58.0F), this.lab.u(14.0F)
         );
         this.pVDzoMEqp(var12, this.autoSpin ? var8 : NmXXf0OJCQv(255, 255, 255, 16), 4.0F * var5);
         spveVzQDbKOY(
            this.autoSpin
               ? "Вращение: Вкл"
               : "Вращение: Выкл",
            var12,
            6.5F * var5,
            var6
         );
         this.buttons.add(new wAMVEvcvlAjKCe9R(var12, () -> this.autoSpin = !this.autoSpin));
         this.CVRoGEo(this.viewportBounds, var5, var8);
         float var13 = this.viewportBounds.x + this.viewportBounds.w + this.lab.u(12.0F);
         float var14 = this.lab.x + this.lab.w - this.lab.u(12.0F) - var13;
         String[] var15 = new String[]{
            "Шаблоны 3D",
            "Точки и Линии",
            "Вращение и Размер"
         };
         float var16 = (var14 - this.lab.u(8.0F)) / 3.0F;

         for (int var17 = 0; var17 < 3; var17++) {
            AmgpzcF0Ecy var18 = new AmgpzcF0Ecy(var13 + var17 * (var16 + this.lab.u(4.0F)), var9, var16, this.lab.u(18.0F));
            boolean var19 = this.activeTab == var17;
            this.pVDzoMEqp(var18, var19 ? var8 : NmXXf0OJCQv(255, 255, 255, var18.contains(this.lab.mouseX, this.lab.mouseY) ? 26 : 14), 5.0F * var5);
            spveVzQDbKOY(var15[var17], var18, 7.5F * var5, var6);
            int var20 = var17;
            this.buttons.add(new wAMVEvcvlAjKCe9R(var18, () -> this.activeTab = var20));
         }

         float var23 = var9 + this.lab.u(24.0F);
         float var24 = var10 - this.lab.u(24.0F);
         AmgpzcF0Ecy var25 = new AmgpzcF0Ecy(var13, var23, var14, var24);
         this.pVDzoMEqp(var25, NmXXf0OJCQv(255, 255, 255, 8), 6.0F * var5);
         if (this.activeTab == 0) {
            this.bDqxI3(var13 + this.lab.u(10.0F), var23 + this.lab.u(10.0F), var14 - this.lab.u(20.0F), var24 - this.lab.u(20.0F), var5, var6, var7, var8);
         } else if (this.activeTab == 1) {
            this.EyJxteRZ(var13 + this.lab.u(10.0F), var23 + this.lab.u(10.0F), var14 - this.lab.u(20.0F), var24 - this.lab.u(20.0F), var5, var6, var7, var8);
         } else {
            this.Yqb3ZfaaZp(var13 + this.lab.u(10.0F), var23 + this.lab.u(10.0F), var14 - this.lab.u(20.0F), var24 - this.lab.u(20.0F), var5, var6, var7, var8);
         }

         float var26 = this.lab.y + this.lab.h - this.lab.u(28.0F);
         AmgpzcF0Ecy var21 = new AmgpzcF0Ecy(this.lab.px(12.0F), var26, this.lab.u(140.0F), this.lab.u(18.0F));
         this.pVDzoMEqp(var21, this.editingName ? NmXXf0OJCQv(60, 130, 240, 180) : NmXXf0OJCQv(255, 255, 255, 16), 4.0F * var5);
         BpxMYuDT(
            "Название: " + (this.editingName ? this.nameBuffer + "_" : this.currentMesh.getName()),
            var21.x + this.lab.u(6.0F),
            var21.y + this.lab.u(4.0F),
            8.0F * var5,
            var6
         );
         this.buttons.add(new wAMVEvcvlAjKCe9R(var21, () -> {
            this.editingName = true;
            this.nameBuffer = this.currentMesh.getName();
         }));
         AmgpzcF0Ecy var22 = new AmgpzcF0Ecy(this.lab.px(158.0F), var26, this.lab.u(130.0F), this.lab.u(18.0F));
         this.pVDzoMEqp(var22, NmXXf0OJCQv(255, 255, 255, 20), 4.0F * var5);
         spveVzQDbKOY("Пресет (" + (this.selectedMeshIdx + 1) + "/" + this.particleList.size() + ")", var22, 8.0F * var5, var6);
         this.buttons.add(new wAMVEvcvlAjKCe9R(var22, () -> {
            this.selectedMeshIdx = (this.selectedMeshIdx + 1) % this.particleList.size();
            this.afqJkd2pf();
         }));
         this.N18DHLbX3d(
            new AmgpzcF0Ecy(this.lab.px(294.0F), var26, this.lab.u(65.0F), this.lab.u(18.0F)),
            "Новый",
            false,
            () -> {
               oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createStar(
                  "custom_" + System.currentTimeMillis(), "Новый партикл"
               );
               this.store.saveParticle(var1x);
               this.particleList = this.store.getCustomParticles();
               this.selectedMeshIdx = this.particleList.size() - 1;
               this.afqJkd2pf();
               vgyNmWZgGeCBq.brandmessage("Создан новый 3D партикл.");
            }
         );
         this.N18DHLbX3d(
            new AmgpzcF0Ecy(this.lab.px(365.0F), var26, this.lab.u(75.0F), this.lab.u(18.0F)),
            "Сохранить",
            false,
            () -> {
               if (this.editingName && !this.nameBuffer.isBlank()) {
                  this.currentMesh.setName(this.nameBuffer.trim());
                  this.editingName = false;
               }

               this.store.saveParticle(this.currentMesh);
               this.particleList = this.store.getCustomParticles();
               vgyNmWZgGeCBq.brandmessage("Сохранён партикл '" + this.currentMesh.getName() + "'.");
            }
         );
         this.N18DHLbX3d(
            new AmgpzcF0Ecy(this.lab.px(446.0F), var26, this.lab.u(65.0F), this.lab.u(18.0F)),
            "Удалить",
            true,
            () -> {
               this.store.removeParticle(this.currentMesh.getId());
               this.particleList = this.store.getCustomParticles();
               this.selectedMeshIdx = 0;
               this.afqJkd2pf();
               vgyNmWZgGeCBq.brandmessage("Удалён 3D партикл.");
            }
         );
      }
   }

   public static float cGhO5gUO(String var0, float var1) {
      return GuiRenderUtil.textWidth(FontFamily.BOLD, var0, var1);
   }

   public int sHZJOXHtg(float var1, float var2) {
      float var3 = this.viewportBounds.x + this.viewportBounds.w * 0.5F;
      float var4 = this.viewportBounds.y + this.viewportBounds.h * 0.5F;
      Matrix3f var5 = new Matrix3f();
      var5.rotateX(this.camPitch);
      var5.rotateY(this.camYaw + this.spinAngle);
      List var6 = this.currentMesh.getVertices();

      for (int var7 = 0; var7 < var6.size(); var7++) {
         float[] var8 = (float[])var6.get(var7);
         Vector3f var9 = new Vector3f(var8[0], var8[1], var8[2]);
         var5.transform(var9);
         float var10 = var3 + var9.x * this.camZoom;
         float var11 = var4 - var9.y * this.camZoom;
         if (Math.hypot(var1 - var10, var2 - var11) <= 10.0 * this.lab.s) {
            return var7;
         }
      }

      return -1;
   }

   public void CVRoGEo(AmgpzcF0Ecy var1, float var2, int var3) {
      float var4 = var1.x() + var1.w * 0.5F;
      float var5 = var1.y() + var1.h * 0.5F;
      int var6 = NmXXf0OJCQv(255, 255, 255, 12);
      GuiRenderUtil.rect(var1.x() + this.lab.u(10.0F), var5, var1.w - this.lab.u(20.0F), 1.0F * var2, 0.0F, var6);
      GuiRenderUtil.rect(var4, var1.y() + this.lab.u(20.0F), 1.0F * var2, var1.h - this.lab.u(30.0F), 0.0F, var6);
      Matrix3f var7 = new Matrix3f();
      var7.rotateX(this.camPitch);
      var7.rotateY(this.camYaw + this.spinAngle);
      List var8 = this.currentMesh.getVertices();
      List var9 = this.currentMesh.getEdges();
      float[][] var10 = new float[var8.size()][2];

      for (int var11 = 0; var11 < var8.size(); var11++) {
         float[] var12 = (float[])var8.get(var11);
         Vector3f var13 = new Vector3f(var12[0], var12[1], var12[2]);
         var7.transform(var13);
         var10[var11][0] = var4 + var13.x * this.camZoom;
         var10[var11][1] = var5 - var13.y * this.camZoom;
      }

      for (int[] var24 : (List<int[]>)(List<?>)var9) {
         int var26 = var24[0];
         int var14 = var24[1];
         if (var26 >= 0 && var26 < var8.size() && var14 >= 0 && var14 < var8.size()) {
            float var15 = var10[var26][0];
            float var16 = var10[var26][1];
            float var17 = var10[var14][0];
            float var18 = var10[var14][1];
            boolean var19 = var26 == this.selectedVertex && var14 == this.connectVertex || var14 == this.selectedVertex && var26 == this.connectVertex;
            int var20 = var19 ? NmXXf0OJCQv(255, 220, 80, 255) : NmXXf0OJCQv(100, 180, 255, 220);
            float var21 = var19 ? 2.5F * var2 : 1.6F * var2;
            ZzcO7RTEx(var15, var16, var17, var18, var21, var20);
         }
      }

      for (int var23 = 0; var23 < var8.size(); var23++) {
         float var25 = var10[var23][0];
         float var27 = var10[var23][1];
         boolean var28 = var23 == this.selectedVertex;
         boolean var29 = var23 == this.connectVertex;
         float var30 = var28 ? 5.5F * var2 : (var29 ? 4.5F * var2 : 3.0F * var2);
         int var31 = var28 ? NmXXf0OJCQv(255, 70, 80, 255) : (var29 ? NmXXf0OJCQv(255, 220, 80, 255) : NmXXf0OJCQv(255, 255, 255, 240));
         GuiRenderUtil.rect(var25 - var30, var27 - var30, var30 * 2.0F, var30 * 2.0F, var30, var31);
         if (var28 || var29) {
            GuiRenderUtil.outline(
               var25 - var30 - 2.0F,
               var27 - var30 - 2.0F,
               (var30 + 2.0F) * 2.0F,
               (var30 + 2.0F) * 2.0F,
               var30 + 2.0F,
               1.2F * var2,
               NmXXf0OJCQv(255, 255, 255, 255)
            );
         }

         BpxMYuDT("T" + var23, var25 + var30 + 3.0F, var27 - 3.0F, 7.0F * var2, NmXXf0OJCQv(220, 230, 255, 220));
      }
   }

   public void NWGCxKv(AmgpzcF0Ecy var1, int var2, float var3) {
      GuiRenderUtil.outline(var1.x(), var1.y(), var1.w, var1.h, var3, Math.max(1.0F, this.lab.s), var2);
   }

   public void pVDzoMEqp(AmgpzcF0Ecy var1, int var2, float var3) {
      GuiRenderUtil.rect(var1.x(), var1.y(), var1.w, var1.h, var3, var2);
   }

   public static void BpxMYuDT(String var0, float var1, float var2, float var3, int var4) {
      GuiRenderUtil.text(FontFamily.BOLD, var0, var1, var2, var3, var4);
   }

   public void close() {
      this.closing = true;
   }

   public void PZdULB3S(String var1, float var2, float var3, float var4, float var5, float var6, float var7, OAENBkuVwfO var8) {
      float var9 = this.lab.s;
      BpxMYuDT(var1 + ": " + String.format("%.2f", var7), var2, var3, 8.0F * var9, this.lab.text(230));
      AmgpzcF0Ecy var10 = new AmgpzcF0Ecy(var2 + this.lab.u(100.0F), var3 + this.lab.u(2.0F), var4 - this.lab.u(100.0F), this.lab.u(10.0F));
      this.pVDzoMEqp(var10, NmXXf0OJCQv(255, 255, 255, 18), 3.0F * var9);
      float var11 = MathHelper.clamp((var7 - var5) / (var6 - var5), 0.0F, 1.0F);
      AmgpzcF0Ecy var12 = new AmgpzcF0Ecy(var10.x, var10.y, var10.w * var11, var10.h);
      this.pVDzoMEqp(var12, this.lab.accent(220), 3.0F * var9);
      this.sliders.add(new AtrwZBPNKrlzcqxj5A(var5, var6, false, () -> var7, var8, var10));
   }

   public void N18DHLbX3d(AmgpzcF0Ecy var1, String var2, boolean var3, Runnable var4) {
      float var5 = this.lab.s;
      int var6 = var3 ? NmXXf0OJCQv(230, 70, 80, 220) : NmXXf0OJCQv(255, 255, 255, var1.contains(this.lab.mouseX, this.lab.mouseY) ? 30 : 16);
      this.pVDzoMEqp(var1, var6, 4.0F * var5);
      spveVzQDbKOY(var2, var1, 8.0F * var5, this.lab.text(240));
      this.buttons.add(new wAMVEvcvlAjKCe9R(var1, var4));
   }

   public void afqJkd2pf() {
      this.particleList = this.store.getCustomParticles();
      if (this.particleList.isEmpty()) {
         oBBsB1lerLZQQu var1 = oBBsB1lerLZQQu.createStar("custom_star_" + System.currentTimeMillis(), "3D Звезда");
         this.store.saveParticle(var1);
         this.particleList = this.store.getCustomParticles();
      }

      if (this.selectedMeshIdx < 0 || this.selectedMeshIdx >= this.particleList.size()) {
         this.selectedMeshIdx = 0;
      }

      this.currentMesh = this.particleList
         .get(this.selectedMeshIdx)
         .copy(this.particleList.get(this.selectedMeshIdx).getId(), this.particleList.get(this.selectedMeshIdx).getName());
      this.nameBuffer = this.currentMesh.getName();
      this.selectedVertex = -1;
      this.connectVertex = -1;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      float var6 = (float)var1.x();
      float var7 = (float)var1.y();
      if (this.isDraggingViewport) {
         this.camYaw = (float)(this.camYaw + (var6 - this.lastMouseX) * 0.01F);
         this.camPitch = (float)(this.camPitch + (var7 - this.lastMouseY) * 0.01F);
         this.camPitch = MathHelper.clamp(this.camPitch, -1.5F, 1.5F);
         this.lastMouseX = var6;
         this.lastMouseY = var7;
         return true;
      } else if (this.draggingSlider != null) {
         this.draggingSlider.apply(var6);
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public static void ZzcO7RTEx(float var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var2 - var0;
      float var7 = var3 - var1;
      float var8 = (float)Math.hypot(var6, var7);
      if (!(var8 < 0.1F)) {
         int var9 = Math.max(1, (int)Math.ceil(var8 / 1.5F));
         float var10 = var6 / var9;
         float var11 = var7 / var9;
         float var12 = var4 * 0.5F;

         for (int var13 = 0; var13 <= var9; var13++) {
            float var14 = var0 + var10 * var13;
            float var15 = var1 + var11 * var13;
            GuiRenderUtil.rect(var14 - var12, var15 - var12, var4, var4, var12, var5);
         }
      }
   }

   public void Yqb3ZfaaZp(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      BpxMYuDT("Настройки размера и вращения", var1, var2, 9.0F * var5, var6);
      float var9 = var2 + this.lab.u(20.0F);
      this.PZdULB3S("Масштаб", var1, var9, var3, 0.1F, 3.0F, this.currentMesh.getScale(), this.currentMesh::setScale);
      var9 += this.lab.u(24.0F);
      this.PZdULB3S("Вращение X", var1, var9, var3, 0.0F, 20.0F, this.currentMesh.getRx(), this.currentMesh::setRx);
      var9 += this.lab.u(24.0F);
      this.PZdULB3S("Вращение Y", var1, var9, var3, 0.0F, 20.0F, this.currentMesh.getRy(), this.currentMesh::setRy);
      var9 += this.lab.u(24.0F);
      this.PZdULB3S(
         "Вращение Z", var1, var9, var3, 0.0F, 20.0F, this.currentMesh.getRz(), this.currentMesh::setRz
      );
   }

   public void bDqxI3(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      BpxMYuDT("Быстрые 3D Шаблоны:", var1, var2, 9.0F * var5, var6);
      BpxMYuDT(
         ZTQCLHvB4.TWaEBy1S88C(
            "pqWHXIyCm8WofvEfFNHanIAJeDOdh34jzpow+Zf81xmiX3sEjtfxzoMtQOAvkFUf5F1+8dhN5zQgJmJsXqEXLnFy+SHkt7DTPEd2uSVFxYIMOqrLKjzv/hqYEjQOxj2tKdF+o9UdEHo="
         ),
         var1,
         var2 + this.lab.u(12.0F),
         7.5F * var5,
         var7
      );
      float var9 = var2 + this.lab.u(28.0F);
      this.rruWb7uNctCv("🧊 Куб (Cube 3D)", var1, var9, var3, () -> {
         oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createCube(this.currentMesh.getId(), this.currentMesh.getName());
         this.currentMesh.setVertices(var1x.getVertices());
         this.currentMesh.setEdges(var1x.getEdges());
         this.selectedVertex = -1;
         vgyNmWZgGeCBq.brandmessage("Загружен шаблон: Куб");
      });
      var9 += this.lab.u(22.0F);
      this.rruWb7uNctCv("🔺 Пирамида (Pyramid 3D)", var1, var9, var3, () -> {
         oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createPyramid(this.currentMesh.getId(), this.currentMesh.getName());
         this.currentMesh.setVertices(var1x.getVertices());
         this.currentMesh.setEdges(var1x.getEdges());
         this.selectedVertex = -1;
         vgyNmWZgGeCBq.brandmessage("Загружен шаблон: Пирамида");
      });
      var9 += this.lab.u(22.0F);
      this.rruWb7uNctCv("\ud83d\udc8e Октаэдр / Алмаз (Diamond 3D)", var1, var9, var3, () -> {
         oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createOctahedron(this.currentMesh.getId(), this.currentMesh.getName());
         this.currentMesh.setVertices(var1x.getVertices());
         this.currentMesh.setEdges(var1x.getEdges());
         this.selectedVertex = -1;
         vgyNmWZgGeCBq.brandmessage("Загружен шаблон: Октаэдр");
      });
      var9 += this.lab.u(22.0F);
      this.rruWb7uNctCv("⭐ 3D Звезда (Star 3D)", var1, var9, var3, () -> {
         oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createStar(this.currentMesh.getId(), this.currentMesh.getName());
         this.currentMesh.setVertices(var1x.getVertices());
         this.currentMesh.setEdges(var1x.getEdges());
         this.selectedVertex = -1;
         vgyNmWZgGeCBq.brandmessage("Загружен шаблон: Звезда");
      });
      var9 += this.lab.u(22.0F);
      this.rruWb7uNctCv("⭕ Кольцо / Круг (Ring 3D)", var1, var9, var3, () -> {
         oBBsB1lerLZQQu var1x = oBBsB1lerLZQQu.createRing(this.currentMesh.getId(), this.currentMesh.getName());
         this.currentMesh.setVertices(var1x.getVertices());
         this.currentMesh.setEdges(var1x.getEdges());
         this.selectedVertex = -1;
         vgyNmWZgGeCBq.brandmessage("Загружен шаблон: Кольцо");
      });
   }

   public boolean charTyped(CharInput var1) {
      if (this.editingName) {
         char var2 = (char)var1.codepoint();
         if (var2 >= ' ' && var2 != 127 && this.nameBuffer.length() < 30) {
            this.nameBuffer = this.nameBuffer + var2;
            return true;
         }
      }

      return super.charTyped(var1);
   }

   public static void spveVzQDbKOY(String var0, AmgpzcF0Ecy var1, float var2, int var3) {
      BpxMYuDT(var0, var1.x() + (var1.w - cGhO5gUO(var0, var2)) * 0.5F, var1.y() + var1.h * 0.5F - var2 * 0.35F, var2, var3);
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.editingName) {
         if (var1.key() == 259 && !this.nameBuffer.isEmpty()) {
            this.nameBuffer = this.nameBuffer.substring(0, this.nameBuffer.length() - 1);
            return true;
         }

         if (var1.key() == 257 || var1.key() == 335) {
            this.editingName = false;
            if (!this.nameBuffer.isBlank()) {
               this.currentMesh.setName(this.nameBuffer.trim());
            }

            return true;
         }
      }

      if (var1.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      float var3 = (float)var1.x();
      float var4 = (float)var1.y();
      int var5 = var1.button();
      if (this.closeBtn.contains(var3, var4)) {
         this.close();
         return true;
      }

      if (this.viewportBounds.contains(var3, var4) && var5 == 0) {
         int var9 = this.sHZJOXHtg(var3, var4);
         if (var9 >= 0) {
            if (this.selectedVertex >= 0 && this.selectedVertex != var9) {
               this.connectVertex = var9;
            } else {
               this.selectedVertex = var9;
            }
         } else {
            this.isDraggingViewport = true;
            this.lastMouseX = var3;
            this.lastMouseY = var4;
         }

         return true;
      } else {
         for (AtrwZBPNKrlzcqxj5A var7 : this.sliders) {
            if (var7.bounds.contains(var3, var4)) {
               this.draggingSlider = var7;
               var7.apply(var3);
               return true;
            }
         }

         for (wAMVEvcvlAjKCe9R var10 : this.buttons) {
            if (var10.bounds.contains(var3, var4)) {
               var10.action.run();
               return true;
            }
         }

         return super.mouseClicked(var1, var2);
      }
   }

   public boolean mouseReleased(Click var1) {
      this.isDraggingViewport = false;
      this.draggingSlider = null;
      return super.mouseReleased(var1);
   }

   public void rruWb7uNctCv(String var1, float var2, float var3, float var4, Runnable var5) {
      AmgpzcF0Ecy var6 = new AmgpzcF0Ecy(var2, var3, var4, this.lab.u(18.0F));
      this.pVDzoMEqp(var6, NmXXf0OJCQv(255, 255, 255, var6.contains(this.lab.mouseX, this.lab.mouseY) ? 30 : 16), 4.0F * this.lab.s);
      spveVzQDbKOY(var1, var6, 8.0F * this.lab.s, this.lab.text(255));
      this.buttons.add(new wAMVEvcvlAjKCe9R(var6, var5));
   }
}
