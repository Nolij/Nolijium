//? if >=26.1 {
package dev.nolij.nolijium.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import dev.nolij.nolijium.impl.Nolijium;
import dev.nolij.nolijium.impl.duck.ISkyRenderer;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(SkyRenderer.class)
public abstract class SkyRendererMixin implements ISkyRenderer {
	
	@Shadow
	@Final
	@Mutable
	private GpuBuffer starBuffer;
	
	@Shadow
	protected abstract GpuBuffer buildStars();
	
	@Override
	public void nolijium$rebuildStars() {
		if (this.starBuffer != null) {
			this.starBuffer.close();
		}
		this.starBuffer = this.buildStars();
	}
	
	@ModifyConstant(method = "buildStars", constant = @Constant(intValue = 1500))
	public int nolijium$drawStars$1500(int constant) {
		return Nolijium.config.starCount;
	}
	
	@ModifyConstant(method = "buildStars", constant = @Constant(floatValue = 0.1F))
	public float nolijium$drawStars$0_1F(float constant) {
		return Nolijium.config.starScale;
	}
}
//? }