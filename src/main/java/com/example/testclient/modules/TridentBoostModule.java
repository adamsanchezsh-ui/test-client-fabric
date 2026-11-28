package com.example.testclient.modules;

import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

/** Multiplies your speed once when a riptide trident launches you. */
public class TridentBoostModule extends Module {
	private final Setting multiplier = num("Multiplier", 2.0, 1.0, 5.0, 0.1);
	private boolean wasRiptide;

	public TridentBoostModule() {
		super("TridentBoost", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		boolean now = p.isUsingRiptide();
		if (now && !wasRiptide) {
			Vec3d v = p.getVelocity();
			p.setVelocity(v.multiply(multiplier.get()));
		}
		wasRiptide = now;
	}

	@Override
	protected void onDisable() {
		wasRiptide = false;
	}
}
