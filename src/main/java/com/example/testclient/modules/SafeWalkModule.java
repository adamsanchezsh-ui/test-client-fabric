package com.example.testclient.modules;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

/** Sneaks automatically when you are about to walk off an edge. */
public class SafeWalkModule extends Module {
	private boolean pressed;

	public SafeWalkModule() {
		super("SafeWalk", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		Vec3d v = p.getVelocity();
		BlockPos ahead = BlockPos.ofFloored(p.getX() + v.x * 4.0, p.getY() - 0.5, p.getZ() + v.z * 4.0);
		boolean edge = p.isOnGround() && mc.world.getBlockState(ahead).getCollisionShape(mc.world, ahead).isEmpty();
		if (edge != pressed) {
			mc.options.sneakKey.setPressed(edge);
			pressed = edge;
		}
	}

	@Override
	protected void onDisable() {
		if (pressed) {
			mc.options.sneakKey.setPressed(false);
			pressed = false;
		}
	}
}
