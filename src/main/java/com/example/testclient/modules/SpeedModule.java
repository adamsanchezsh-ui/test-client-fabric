package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class SpeedModule extends Module {
	private final Setting multiplier = num("Multiplier", 1.15, 1.0, 2.0, 0.01);
	private final Setting maxSpeed = num("Max speed", 0.6, 0.2, 1.5, 0.05);

	public SpeedModule() {
		super("Speed", GLFW.GLFW_KEY_H);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		boolean moving = p.forwardSpeed != 0 || p.sidewaysSpeed != 0;
		if (!moving || !p.isOnGround()) {
			return;
		}
		Vec3d v = p.getVelocity();
		double x = v.x * multiplier.get();
		double z = v.z * multiplier.get();
		double h = Math.sqrt(x * x + z * z);
		if (h > maxSpeed.get()) {
			x *= maxSpeed.get() / h;
			z *= maxSpeed.get() / h;
		}
		p.setVelocity(x, v.y, z);
	}
}
