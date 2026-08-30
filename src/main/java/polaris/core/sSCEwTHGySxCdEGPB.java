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


import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.function.Function;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Util;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

@esYAbDw
@VaQXV
@dtp3NYrM8Z
@SRt3sbY
@nGBvL
public final class sSCEwTHGySxCdEGPB {
   public static final RenderLayer CRYSTAL_GLOW = hXLKEX5ok6BQVO.create("crystal_glow", 4096, sSCEwTHGySxCdEGPB.CRYSTAL_GLOW_PIPELINE);
   public static final RenderPipeline TARGET_LIGHTNING_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/target_lightning")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final Function<Identifier, RenderLayer> WORLD_PARTICLES_GLOW = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("world_particles_glow", 2048, sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW_PIPELINE, var0)
   );
   public static final RenderPipeline CHINA_HAT_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/china_hat")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLE_FAN)
         .build()
   );
   public static final RenderPipeline TRAILS_ALPHA_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("cataclysm", "trails_alpha"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
   public static final RenderLayer TARGET_LIGHTNING = hXLKEX5ok6BQVO.create("target_lightning", 16384, TARGET_LIGHTNING_PIPELINE);
   public static final RenderPipeline GUI_ARROW_BLEND_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/gui_arrow_blend")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final RenderPipeline WORLD_PARTICLES_COLOR_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("cataclysm", "world_particles_color"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(KUZRRBRmob())
         .build()
   );
   public static final RenderPipeline BLOOM_ESP_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/bloom_esp")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final Function<Identifier, RenderLayer> ROMB_ESP = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("wtex", 1536, sSCEwTHGySxCdEGPB.ROMB_ESP_PIPELINE, var0)
   );
   public static final Function<Identifier, RenderLayer> GRAFFITI_DECAL = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("graffiti_decal", 2048, sSCEwTHGySxCdEGPB.GRAFFITI_DECAL_PIPELINE, var0)
   );
   public static final RenderPipeline CRYSTAL_GLOW_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/crystal_glow")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final Function<Identifier, RenderLayer> CLICKGUI_CLOSE = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("clickgui_close", 1536, sSCEwTHGySxCdEGPB.CLICKGUI_CLOSE_PIPELINE, var0)
   );
   public static final RenderPipeline CRYSTAL_FILLED_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/crystal_filled")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final RenderLayer CHINA_HAT_OUTLINE = hXLKEX5ok6BQVO.create("china_hat_outline", 4096, sSCEwTHGySxCdEGPB.CHINA_HAT_OUTLINE_PIPELINE);
   public static final RenderLayer WORLD_PARTICLES_QUADS = hXLKEX5ok6BQVO.create("world_particles_cube", 2048, WORLD_PARTICLES_COLOR_PIPELINE);
   public static final RenderPipeline CLICKGUI_CLOSE_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/clickgui_close")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final RenderPipeline ROMB_ESP_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/wtex")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final Function<Identifier, RenderLayer> GHOSTS_ESP = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("wtex", 1536, sSCEwTHGySxCdEGPB.GHOSTS_ESP_PIPELINE, var0)
   );
   public static final Function<Identifier, RenderLayer> GUI_ARROW_BLEND = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("gui_arrow_blend", 256, GUI_ARROW_BLEND_PIPELINE, var0)
   );
   public static final RenderPipeline CHAIN_ESP_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/wtex")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final RenderPipeline WORLD_PARTICLES_GLOW_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("cataclysm", "world_particles_glow"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(KUZRRBRmob())
         .withSampler("Sampler0")
         .build()
   );
   public static final RenderLayer WORLD_PARTICLES_LINES = hXLKEX5ok6BQVO.create("world_particles_lines", 2048, sSCEwTHGySxCdEGPB.WORLD_PARTICLES_LINES_PIPELINE);
   public static final RenderPipeline CHINA_HAT_OUTLINE_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/china_hat_outline")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINE_STRIP)
         .build()
   );
   public static final RenderPipeline WORLD_PARTICLES_LINES_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("cataclysm", "world_particles_lines"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(KUZRRBRmob())
         .build()
   );
   public static final RenderPipeline CRYSTAL_FILLED_TRIANGLES_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/crystal_filled_tri")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline GRAFFITI_DECAL_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(Identifier.of("cataclysm", "graffiti_decal"))
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final Function<Identifier, RenderLayer> BLOOM_ESP = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("bloom_esp", 2048, BLOOM_ESP_PIPELINE, var0)
   );
   public static final RenderPipeline GHOSTS_ESP_PIPELINE = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/wtex")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(KUZRRBRmob())
         .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
   public static final RenderLayer CHINA_HAT = hXLKEX5ok6BQVO.create("china_hat", 8192, CHINA_HAT_PIPELINE);
   public static final RenderLayer TRAILS_ALPHA = hXLKEX5ok6BQVO.create("trails_alpha", 16384, TRAILS_ALPHA_PIPELINE);
   public static final RenderLayer CRYSTAL_FILLED = hXLKEX5ok6BQVO.create("crystal_filled", 8192, CRYSTAL_FILLED_PIPELINE);
   public static final RenderLayer CRYSTAL_FILLED_TRIANGLES = hXLKEX5ok6BQVO.create("crystal_filled_tri", 8192, CRYSTAL_FILLED_TRIANGLES_PIPELINE);
   public static final Function<Identifier, RenderLayer> CHAIN_ESP = Util.memoize(
      var0 -> hXLKEX5ok6BQVO.create("wtex", 1536, CHAIN_ESP_PIPELINE, var0)
   );

   public sSCEwTHGySxCdEGPB() {
   }

   public static BlendFunction KUZRRBRmob() {
      return WiOGBcsT4VFTbov.useSafeWorldEffects() ? BlendFunction.TRANSLUCENT : BlendFunction.LIGHTNING;
   }
}
