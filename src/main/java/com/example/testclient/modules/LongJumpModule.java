package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class LongJumpModule extends Module {
	private final Setting boost = num("Boost", 1.8, 1.0, 4.0, 0.1);

	public LongJumpModule() {
		super("LongJump", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		boolean moving = p.forwardSpeed != 0 || p.sidewaysSpeed != 0;
		if (mc.options.jumpKey.isPressed() && p.isOnGround() && moving) {
			Vec3d v = p.getVelocity();
			p.setVelocity(v.x * boost.get(), v.y, v.z * boost.get());
		}
	}
}
