package dev.nolij.nolijium.impl;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public enum NolijiumKeyBind {
	
	TOGGLE_LIGHT_LEVEL_OVERLAY("nolijium.toggle_light_level_overlay", GLFW.GLFW_KEY_F7),
	
	;
	
	//? if >=26.1 {
	public static class CategoryHolder {
		// needed so that we can access from the enum constructor
		public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath(NolijiumConstants.MOD_ID, "general"));
	}
	//? }
	
	public final KeyMapping value;
	
	public boolean isPressed() {
		return value.isDown();
	}
	
	public boolean wasPressed() {
		return value.consumeClick();
	}
	
	public void flush() {
		//noinspection StatementWithEmptyBody
		while (value.consumeClick());
	}
	
	NolijiumKeyBind(String translationKey, int code) {
		this.value = new KeyMapping(translationKey, InputConstants.Type.KEYSYM, code,
			//? if <26.1 {
			/*"nolijium"
			*///? } else
			CategoryHolder.CATEGORY
		);
	}
	
}
