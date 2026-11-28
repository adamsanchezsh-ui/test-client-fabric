package com.example.testclient.modules;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class KillAuraModule extends Module {
	private final Setting range = num("Range", 3.5, 2.0, 6.0, 0.1);
	private final Setting onlyPlayers = bool("Players only", false);

	public KillAuraModule() {
		super("KillAura", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		if (p.getAttackCooldownProgress(0.5f) < 1.0f) {
			return;
		}
		LivingEntity best = null;
		double bestDist = range.get() * range.get();
		for (Entity e : mc.world.getEntities()) {
			if (!(e instanceof LivingEntity le) || e == p || !le.isAlive()
					|| !(e instanceof PlayerEntity || (!onlyPlayers.getBool() && e instanceof HostileEntity))) {
				continue;
			}
			double d = p.squaredDistanceTo(le);
			if (d < bestDist) {
				bestDist = d;
				best = le;
			}
		}
		if (best != null) {
			mc.interactionManager.attackEntity(p, best);
			p.swingHand(Hand.MAIN_HAND);
		}
	}
}
