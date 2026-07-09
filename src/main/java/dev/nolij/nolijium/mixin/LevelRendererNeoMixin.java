package dev.nolij.nolijium.mixin;

//? if >=21.1 {
//?} else {
/*import com.mojang.blaze3d.vertex.PoseStack;
*///?}
import dev.nolij.nolijium.impl.Nolijium;
import dev.nolij.nolijium.impl.render.NolijiumLightOverlayRenderer;
import dev.nolij.nolijium.impl.render.BlockOutlineMultiBufferSourceWrapper;
	import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
	import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
	import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LevelRenderer.class, priority = 1100)
public class LevelRendererNeoMixin {
	
	@Inject(method = "setSectionDirty(IIIZ)V", at = @At("RETURN"))
	private void nolijium$triggerLightOverlayUpdate(int x, int y, int z, boolean important, CallbackInfo ci) {
		NolijiumLightOverlayRenderer.invalidateSection(x, y, z);
		// Invalidate section below, in case it now needs to show light levels on its topmost blocks
		NolijiumLightOverlayRenderer.invalidateSection(x, y - 1, z);
	}
	
	//? if >=26.1 {
	@ModifyVariable(method = "renderLevel", at = @At("HEAD"), name = "shouldRenderSky", argsOnly = true)
	private boolean nolijium$renderLevel$disableSky(boolean renderSky) {
		return renderSky && !Nolijium.config.disableSky;
	}
	
	@ModifyVariable(method = "renderBlockOutline", at = @At("HEAD"), name = "bufferSource", argsOnly = true)
	private MultiBufferSource.BufferSource wrapBuffersWithColor(MultiBufferSource.BufferSource original) {
		// TODO we need to make a wrapper that extends MultiBufferSource.BufferSource rather than just using the interface
		// Until this custom outlines will still render with the default color
		/*
		if (Nolijium.blockChromaProvider != null) {
			return new BlockOutlineMultiBufferSourceWrapper(original);
		} else {
			return original;
		}
		*/
		return original;
	}
	//? } else if >=21.1 <26.1 {
	/*@WrapWithCondition(
		method = "renderLevel",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V")
	)
	public boolean nolijium$renderLevel$renderSky(LevelRenderer instance, Matrix4f matrix4f1, Matrix4f matrix4f2, float v, Camera camera, boolean b, Runnable runnable) {
		return !Nolijium.config.disableSky;
	}
	
	// fix crash if star count is too low
	@Inject(
		method = "drawStars",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/blaze3d/vertex/BufferBuilder;buildOrThrow()Lcom/mojang/blaze3d/vertex/MeshData;"
		)
	)
	public void nolijium$drawStars$buildOrThrow(Tesselator p_350542_, CallbackInfoReturnable<?> cir, @Local BufferBuilder bufferBuilder) {
		for (int i = 0; i < 4; i++)
			bufferBuilder.addVertex(0, 0, 0);
	}
	
	@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;onDrawHighlight(Lnet/minecraft/client/renderer/LevelRenderer;Lnet/minecraft/client/Camera;Lnet/minecraft/world/phys/HitResult;Lnet/minecraft/client/DeltaTracker;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)Z"), index = 5)
	private MultiBufferSource wrapBuffersWithColor(MultiBufferSource original) {
		if (Nolijium.blockChromaProvider != null) {
			return new BlockOutlineMultiBufferSourceWrapper(original);
		} else {
			return original;
		}
	}
	*///? } else {
	/*@WrapWithCondition(
		method = "renderLevel",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V")
	)
	public boolean nolijium$renderLevel$renderSky(LevelRenderer instance, PoseStack f8, Matrix4f f9, float j, Camera f3, boolean f4, Runnable f5) {
		return !Nolijium.config.disableSky;
	}
	
	// fix crash if star count is too low
	@Inject(
		method = "drawStars",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/blaze3d/vertex/BufferBuilder;end()Lcom/mojang/blaze3d/vertex/BufferBuilder$RenderedBuffer;"
		)
	)
	public void nolijium$drawStars$buildOrThrow(BufferBuilder builder, CallbackInfoReturnable<?> cir) {
		for (int i = 0; i < 4; i++)
			builder.vertex(0, 0, 0).endVertex();
	}
	
	@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/ForgeHooksClient;onDrawHighlight(Lnet/minecraft/client/renderer/LevelRenderer;Lnet/minecraft/client/Camera;Lnet/minecraft/world/phys/HitResult;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)Z"), index = 5)
	private MultiBufferSource wrapBuffersWithColor(MultiBufferSource original) {
		if (Nolijium.blockChromaProvider != null) {
			return new BlockOutlineMultiBufferSourceWrapper(original);
		} else {
			return original;
		}
	}
	*///? }
	
}
