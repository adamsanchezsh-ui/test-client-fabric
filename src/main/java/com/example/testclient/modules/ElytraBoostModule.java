package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

/** While gliding, holding forward pushes you along your look direction. */
public class ElytraBoostModule extends Module {
	private final Setting strength = num("Strength", 1.0, 0.5, 3.0, 0.1);

	public ElytraBoostModule() {
		super("ElytraBoost", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		if (p.isFallFlying() && mc.options.forwardKey.isPressed()) {
			Vec3d look = p.getRotationVector();
			p.setVelocity(p.getVelocity().add(look.multiply(0.05 * strength.get())));
		}
	}
}
