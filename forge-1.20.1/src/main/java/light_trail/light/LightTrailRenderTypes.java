package light_trail.light;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.lwjgl.opengl.GL11;

import java.util.function.Function;

@OnlyIn(Dist.CLIENT)
public class LightTrailRenderTypes {
    /*
    public static final ParticleRenderType TRAIL = new ParticleRenderType() {
        public void begin(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.blendFuncSeparate(
                    GL11.GL_SRC_ALPHA, GL11.GL_ONE,
                    GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA
            );
            Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
            RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.setShader(GameRenderer::getParticleShader);
            Minecraft mc = Minecraft.getInstance();
            mc.gameRenderer.lightTexture().turnOnLightLayer();
            bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }

        public void end(Tesselator tesselator) {
            tesselator.getBuilder().setQuadSorting(VertexSorting.DISTANCE_TO_ORIGIN);
            tesselator.end();
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            Minecraft mc = Minecraft.getInstance();
            mc.gameRenderer.lightTexture().turnOffLightLayer();
        }


        public String toString() {
            return "light_trail_mod:light_trail";
        }
    };
    */
    public static final Function<ResourceLocation, ParticleRenderType> Light_Trail = Util.memoize((texturePath) -> {
        return new ParticleRenderType() {
            public void begin(BufferBuilder bufferBuilder, TextureManager textureManager) {
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.blendFuncSeparate(
                        GL11.GL_SRC_ALPHA, GL11.GL_ONE,
                        GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA
                );
                Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
                RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(true);
                RenderSystem.setShader(GameRenderer::getParticleShader);
                RenderSystem.setShaderTexture(0, texturePath);
                Minecraft mc = Minecraft.getInstance();
                mc.gameRenderer.lightTexture().turnOnLightLayer();
                bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
            }

            public void end(Tesselator tesselator) {
                tesselator.getBuilder().setQuadSorting(VertexSorting.DISTANCE_TO_ORIGIN);
                tesselator.end();
                RenderSystem.disableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableCull();
                Minecraft mc = Minecraft.getInstance();
                mc.gameRenderer.lightTexture().turnOffLightLayer();
            }

            public String toString() {
                return "light_trail_mod:light_trail";
            }
        };
    });
}
