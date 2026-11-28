package com.example.testclient.modules;

import org.lwjgl.glfw.GLFW;

public class ZoomModule extends Module {
	public static volatile boolean active;
	public static volatile double FACTOR = 4.0;
	private final Setting zoom = num("Zoom", 4.0, 1.5, 10.0, 0.5);

	public ZoomModule() {
		super("Zoom", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	protected void onEnable() {
		active = true;
		FACTOR = zoom.get();
	}

	@Override
	public void onTick() {
		FACTOR = zoom.get();
	}

	@Override
	protected void onDisable() {
		active = false;
	}
}
