package com.example.testclient.modules;

import net.minecraft.block.BlockState;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

/** Breaks the nearest block within reach, one at a time. */
public class NukerModule extends Module {
	private static final int RADIUS = 4;
	private static final double MAX_DIST_SQ = 4.2 * 4.2;

	public NukerModule() {
		super("Nuker", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		Vec3d eye = p.getEyePos();
		BlockPos origin = p.getBlockPos();
		BlockPos best = null;
		double bestDist = Double.MAX_VALUE;
		for (BlockPos pos : BlockPos.iterate(origin.add(-RADIUS, -RADIUS, -RADIUS), origin.add(RADIUS, RADIUS, RADIUS))) {
			BlockState s = mc.world.getBlockState(pos);
			if (s.isAir() || !s.getFluidState().isEmpty() || s.getHardness(mc.world, pos) < 0) {
				continue;
			}
			if (pos.equals(origin.down())) {
				continue;
			}
			double d = eye.squaredDistanceTo(Vec3d.ofCenter(pos));
			if (d <= MAX_DIST_SQ && d < bestDist) {
				bestDist = d;
				best = pos.toImmutable();
			}
		}
		if (best != null) {
			Vec3d c = Vec3d.ofCenter(best);
			Direction side = Direction.getFacing(eye.x - c.x, eye.y - c.y, eye.z - c.z);
			mc.interactionManager.updateBlockBreakingProgress(best, side);
			p.swingHand(Hand.MAIN_HAND);
		}
	}
}
