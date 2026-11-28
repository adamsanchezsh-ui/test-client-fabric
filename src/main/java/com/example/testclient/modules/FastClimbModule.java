package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class FastClimbModule extends Module {
	private final Setting speed = num("Speed", 0.3, 0.15, 0.8, 0.05);

	public FastClimbModule() {
		super("FastClimb", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		if (p.isClimbing() && p.horizontalCollision) {
			Vec3d v = p.getVelocity();
			p.setVelocity(v.x, Math.max(v.y, speed.get()), v.z);
		}
	}
}
