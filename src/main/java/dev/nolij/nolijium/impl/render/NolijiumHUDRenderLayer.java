//? if >=21.1 {
package dev.nolij.nolijium.impl.render;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if <26.1 {
/*import net.minecraft.client.gui.LayeredDraw;
*///? } else
import net.neoforged.neoforge.client.gui.GuiLayer;
import org.jetbrains.annotations.NotNull;

public class NolijiumHUDRenderLayer extends NolijiumHUD implements GuiLayer {
	
	@Override
	protected boolean isDebugScreenOpen() {
		return Minecraft.getInstance().getDebugOverlay().showDebugScreen();
	}
	
	@Override
	public void render(@NotNull GuiGraphicsExtractor guiGraphics, @NotNull DeltaTracker deltaTracker) {
		this.render(guiGraphics);
	}
	
}
//? }