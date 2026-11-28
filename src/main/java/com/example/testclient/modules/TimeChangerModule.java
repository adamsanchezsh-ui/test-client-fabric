package com.example.testclient.modules;

import org.lwjgl.glfw.GLFW;

/** Client-side time of day (0 = sunrise, 6000 = noon, 12000 = sunset, 18000 = midnight). */
public class TimeChangerModule extends Module {
	private final Setting time = num("Time", 6000, 0, 24000, 500);

	public TimeChangerModule() {
		super("TimeChanger", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		mc.world.setTimeOfDay((long) time.get());
	}
}
