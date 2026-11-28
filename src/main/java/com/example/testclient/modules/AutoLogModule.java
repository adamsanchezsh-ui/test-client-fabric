package com.example.testclient.modules;

import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Disconnects when your health drops to the set value. */
public class AutoLogModule extends Module {
	private final Setting health = num("Health", 6, 1, 19, 1);

	public AutoLogModule() {
		super("AutoLog", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		if (mc.player.getHealth() <= health.get() && mc.getNetworkHandler() != null) {
			mc.getNetworkHandler().getConnection().disconnect(Text.literal("[AutoLog] Health was " + (int) mc.player.getHealth()));
		}
	}
}
