package dev.nolij.nolijium.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.nolij.nolijium.impl.Nolijium;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	
	@ModifyExpressionValue(
		method = "bobHurt", 
		//? if <26.1 {
		/*at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getHurtDir()F")
		*///? } else
		at = @At(value = "FIELD", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/client/renderer/state/level/CameraEntityRenderState;hurtDir:F")
	)
	public float nolijium$bobHurt$getHurtDir(float hurtDir) {
		if (Nolijium.config.revertDamageCameraTilt)
			return 0F;
		
		return hurtDir;
	}
	
	//? if <26.1 {
	/*@WrapWithCondition(
		method = "tick", 
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;tickRain(Lnet/minecraft/client/Camera;)V")
	)
	public boolean nolijium$tick$tickRain(LevelRenderer instance, Camera d1) {
		return !Nolijium.config.disableWeatherTicking;
	}
	*///? }
}
