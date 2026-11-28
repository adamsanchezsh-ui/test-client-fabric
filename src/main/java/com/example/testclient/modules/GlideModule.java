package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class GlideModule extends Module {
	private final Setting fallSpeed = num("Fall speed", 0.1, 0.02, 0.5, 0.01);

	public GlideModule() {
		super("Glide", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		Vec3d v = p.getVelocity();
		if (!p.isOnGround() && !p.isTouchingWater() && v.y < (-fallSpeed.get())) {
			p.setVelocity(v.x, (-fallSpeed.get()), v.z);
		}
	}
}
