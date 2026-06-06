package dev.nolij.nolijium.impl.util;


import net.minecraft.resources.Identifier;

import java.util.Comparator;

public final class ResourceLocationComparator implements Comparator<Identifier> {
	
	public static final ResourceLocationComparator INSTANCE = new ResourceLocationComparator();
	
	private static boolean isVanillaNamespace(Identifier location) {
		return location.getNamespace().equals("minecraft");
	}
	
	@Override
	public int compare(Identifier left, Identifier right) {
		final boolean leftIsVanilla = isVanillaNamespace(left);
		final boolean rightIsVanilla = isVanillaNamespace(right);
		if (leftIsVanilla ^ rightIsVanilla) {
			if (leftIsVanilla)
				return -1;
			
			return 1;
		}
		
		return left.compareNamespaced(right);
	}
	
}
