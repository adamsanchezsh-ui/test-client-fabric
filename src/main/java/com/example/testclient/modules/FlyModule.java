package com.example.testclient.modules;

import org.lwjgl.glfw.GLFW;

public class FlyModule extends Module {
	private final Setting speed = num("Speed", 1.0, 0.5, 5.0, 0.1);

	public FlyModule() {
		super("Fly", GLFW.GLFW_KEY_G);
	}

	@Override
	public void onTick() {
		mc.player.getAbilities().allowFlying = true;
		mc.player.getAbilities().flying = true;
		mc.player.getAbilities().setFlySpeed((float) (0.05 * speed.get()));
	}

	@Override
	protected void onDisable() {
		if (mc.player != null) {
			mc.player.getAbilities().setFlySpeed(0.05f);
		}
		if (mc.player != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
			mc.player.getAbilities().flying = false;
			mc.player.getAbilities().allowFlying = false;
		}
	}
}
