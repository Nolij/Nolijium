package dev.nolij.nolijium.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.nolij.nolijium.impl.Nolijium;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(TextureAtlas.class)
public class TextureAtlasMixin {
	
	@WrapOperation(
		method = "cycleAnimationFrames",
		//? if <26.1 {
		/*at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/TextureAtlas;animatedTextures:Ljava/util/List;")
		*///? } else
		at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/TextureAtlas;animatedTexturesStates:Ljava/util/List;")
	)
	public <T> List<T> nolijium$cycleAnimationFrames$animatedTextures(TextureAtlas instance, Operation<List<T>> original) {
		if (Nolijium.config.disableTextureAnimations)
			return List.of();
		
		return original.call(instance);
	}
	
}
