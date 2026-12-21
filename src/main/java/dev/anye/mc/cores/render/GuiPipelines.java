package dev.anye.mc.cores.render;

import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.DebugPrimitiveRenderPipelineVariant;

public class GuiPipelines {
	public static final GuiPipeline QUADS = GuiPipeline.of(() -> RenderPipelines.debugPrimitive(
			new RenderPipelines.DebugPrimitiveParameters(DebugPrimitiveRenderPipelineVariant.QUADS, null)));

	public static final GuiPipeline FAN = GuiPipeline.of(() -> RenderPipelines.debugPrimitive(
			new RenderPipelines.DebugPrimitiveParameters(DebugPrimitiveRenderPipelineVariant.TRIANGLE_FAN, null)));


	private GuiPipelines(){}
}
