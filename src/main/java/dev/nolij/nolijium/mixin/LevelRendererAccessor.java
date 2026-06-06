package dev.nolij.nolijium.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LevelRenderer.class)
public interface LevelRendererAccessor {
	
	//? if <26.1 {
	/*@Invoker("createStars")
	void nolijium$createStars();
	*///? } else {
	@Accessor("skyRenderer")
	SkyRenderer nolijium$skyRenderer();
	//? }
}
