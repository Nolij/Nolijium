package dev.nolij.nolijium.impl.render;

//? if <21.1 {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.neoforge.client.gui.overlay.ForgeGui;
import net.neoforged.neoforge.client.gui.overlay.IGuiOverlay;

public class NolijiumHUDOverlay extends NolijiumHUD implements IGuiOverlay {
	@Override
	protected boolean isDebugScreenOpen() {
		return Minecraft.getInstance().options.renderDebug;
	}
	
	@Override
	public void render(ForgeGui forgeGui, GuiGraphicsExtractor guiGraphics, float f, int i, int j) {
		this.render(guiGraphics);
	}
}
*///?}