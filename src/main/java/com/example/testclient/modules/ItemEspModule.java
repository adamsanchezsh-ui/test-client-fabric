package com.example.testclient.modules;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import org.lwjgl.glfw.GLFW;

/** Makes dropped items glow. Checked every 10 ticks to stay cheap. */
public class ItemEspModule extends Module {
	private int ticks;

	public ItemEspModule() {
		super("ItemESP", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		if (++ticks < 10) {
			return;
		}
		ticks = 0;
		for (Entity e : mc.world.getEntities()) {
			if (e instanceof ItemEntity && !e.isGlowing()) {
				e.setGlowing(true);
			}
		}
	}

	@Override
	protected void onDisable() {
		if (mc.world == null) {
			return;
		}
		for (Entity e : mc.world.getEntities()) {
			if (e instanceof ItemEntity) {
				e.setGlowing(false);
			}
		}
	}
}
