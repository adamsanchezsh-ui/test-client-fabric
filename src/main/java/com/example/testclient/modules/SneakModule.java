package com.example.testclient.modules;

import org.lwjgl.glfw.GLFW;

public class SneakModule extends Module {
	public SneakModule() {
		super("Sneak", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		mc.options.sneakKey.setPressed(true);
	}

	@Override
	protected void onDisable() {
		mc.options.sneakKey.setPressed(false);
	}
}
