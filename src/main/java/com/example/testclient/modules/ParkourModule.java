package com.example.testclient.modules;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

/** Jumps automatically at the edge of a block. */
public class ParkourModule extends Module {
	public ParkourModule() {
		super("Parkour", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		boolean moving = p.forwardSpeed != 0 || p.sidewaysSpeed != 0;
		if (!moving || !p.isOnGround() || p.isSneaking()) {
			return;
		}
		Vec3d v = p.getVelocity();
		BlockPos ahead = BlockPos.ofFloored(p.getX() + v.x * 3.0, p.getY() - 0.5, p.getZ() + v.z * 3.0);
		if (mc.world.getBlockState(ahead).getCollisionShape(mc.world, ahead).isEmpty()) {
			p.jump();
		}
	}
}
