package dev.nolij.nolijium.impl.render;

//? if <26.1 {
/*import net.minecraft.client.renderer.RenderStateShard;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.util.FastColor;
*///? }
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.nolij.nolijium.impl.Nolijium;
import dev.nolij.nolijium.impl.util.PlatformUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;

import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

public class ChromaShapeRenderer {
	
	//? if <26.1 {
	/*private static final RenderType CHROMA_OVERLAY = RenderType.create(
		"nolijium_chroma_overlay", 
		DefaultVertexFormat.POSITION_COLOR, 
		VertexFormat.Mode.TRIANGLE_STRIP, 
		1536, 
		false, 
		true, 
		RenderType.CompositeState.builder()
			.setShaderState(RenderStateShard.POSITION_COLOR_SHADER)
			.setLayeringState(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
			.setOutputState(RenderStateShard.ITEM_ENTITY_TARGET)
			.setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
			.setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
			.setCullState(RenderStateShard.CULL)
			.createCompositeState(false));
	*///? }
	
	private static void drawBox(
		PoseStack poseStack,
		VertexConsumer consumer,
		float minX,
		float minY,
		float minZ,
		float maxX,
		float maxY,
		float maxZ,
		float red,
		float green,
		float blue,
		float alpha
	) {
		Matrix4f matrix4f = poseStack.last().pose();
		consumer.addVertex(matrix4f, minX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, minY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, minX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, minZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, maxZ).setColor(red, green, blue, alpha);
		consumer.addVertex(matrix4f, maxX, maxY, maxZ).setColor(red, green, blue, alpha);
	}
	
	private static void drawBox(
		PoseStack poseStack,
		VertexConsumer consumer,
		double minX,
		double minY,
		double minZ,
		double maxX,
		double maxY,
		double maxZ,
		float red,
		float green,
		float blue,
		float alpha
	) {
		drawBox(poseStack, consumer, (float)minX, (float)minY, (float)minZ, (float)maxX, (float)maxY, (float)maxZ, red, green, blue, alpha);
	}
	
	private static void renderInnerOverlay(PoseStack poseStack, MultiBufferSource bufferSource, VoxelShape shape, float red, float green, float blue, float alpha) {
		//? if <26.1 {
		/*VertexConsumer boxConsumer = bufferSource.getBuffer(CHROMA_OVERLAY);
		*///? } else
		VertexConsumer boxConsumer = bufferSource.getBuffer(RenderTypes.debugFilledBox());
		shape.forAllBoxes((x1, y1, z1, x2, y2, z2) ->
			drawBox(poseStack, boxConsumer, x1, y1, z1, x2, y2, z2, red, green, blue, alpha));
	}
	
	private static void renderOuterOverlay(PoseStack poseStack, MultiBufferSource bufferSource, VoxelShape shape, float red, float green, float blue, float alpha) {
		var pose = poseStack.last();
		//? if <26.1 {
		/*var lineConsumer = bufferSource.getBuffer(RenderType.lines());
		*///? } else
		var lineConsumer = bufferSource.getBuffer(RenderTypes.lines());
		int color = ARGB.color((int) (alpha * 255F), (int) (red * 255F), (int) (green * 255F), (int) (blue * 255F));
		shape.forAllEdges((x1, y1, z1, x2, y2, z2) -> {
			float nx = (float) (x2 - x1);
			float ny = (float) (y2 - y1);
			float nz = (float) (z2 - z1);
			float norm = (nx * nx + ny * ny + nz * nz);
			nx /= norm;
			ny /= norm;
			nz /= norm;
			PlatformUtil.addLineVertex(pose, lineConsumer, (float) x1, (float) y1, (float) z1, color, nx, ny, nz);
			PlatformUtil.addLineVertex(pose, lineConsumer, (float) x2, (float) y2, (float) z2, color, nx, ny, nz);
		});
	}
	
	public static void render(PoseStack poseStack, VoxelShape shape, double x, double y, double z, float red, float green, float blue, float alpha) {
		if (alpha == 0)
			return;
		
		poseStack.pushPose();
		poseStack.translate(x, y, z);
		
		var bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
		renderInnerOverlay(poseStack, bufferSource, shape, red, green, blue, alpha);
		if (Nolijium.blockChromaProvider != null)
			renderOuterOverlay(poseStack, bufferSource, shape, red, green, blue, 1F);
		
		poseStack.popPose();
	}
	
}
