package com.example.testclient.accounts;

import com.example.testclient.mixin.MinecraftClientAccessor;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.session.Session;
import net.minecraft.util.Uuids;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * Offline (cracked) accounts. They only work on offline-mode servers; the main account is the one
 * the game was started with and is always available to switch back to.
 */
public final class AccountManager {
	private static final String[] ADJ = {"Swift", "Silent", "Brave", "Lucky", "Cosmic", "Frozen", "Crimson", "Mellow", "Rapid", "Shadow", "Sunny", "Wild"};
	private static final String[] NOUN = {"Fox", "Wolf", "Panda", "Falcon", "Otter", "Tiger", "Raven", "Lynx", "Bear", "Hawk", "Moose", "Crab"};
	private static final Random RNG = new Random();
	private static final List<String> accounts = new ArrayList<>();
	private static Session mainSession;

	private AccountManager() {}

	private static Path file() {
		return FabricLoader.getInstance().getConfigDir().resolve("testclient-accounts.txt");
	}

	public static void init() {
		mainSession = MinecraftClient.getInstance().getSession();
		load();
	}

	private static void load() {
		accounts.clear();
		try {
			Path f = file();
			if (Files.exists(f)) {
				for (String line : Files.readAllLines(f)) {
					String n = line.trim();
					if (valid(n) && !accounts.contains(n)) {
						accounts.add(n);
					}
				}
			}
		} catch (IOException ignored) {
			// start with an empty list
		}
	}

	private static void save() {
		try {
			Files.write(file(), accounts);
		} catch (IOException ignored) {
			// not critical
		}
	}

	public static boolean valid(String n) {
		return n != null && n.matches("[A-Za-z0-9_]{3,16}");
	}

	public static List<String> list() {
		return accounts;
	}

	public static String mainName() {
		return mainSession.getUsername();
	}

	public static String currentName() {
		return MinecraftClient.getInstance().getSession().getUsername();
	}

	/** Creates an account. Empty name = random one. Returns null if the name is invalid. */
	public static String create(String requested) {
		String name;
		if (requested != null && !requested.isBlank()) {
			name = requested.trim();
			if (!valid(name)) {
				return null;
			}
			if (accounts.contains(name)) {
				return name;
			}
		} else {
			do {
				name = ADJ[RNG.nextInt(ADJ.length)] + NOUN[RNG.nextInt(NOUN.length)] + (10 + RNG.nextInt(990));
			} while (accounts.contains(name));
		}
		accounts.add(name);
		save();
		return name;
	}

	public static void delete(String name) {
		accounts.remove(name);
		save();
	}

	private static Session offline(String name) {
		return new Session(name, Uuids.getOfflinePlayerUuid(name), "0", Optional.empty(), Optional.empty(), Session.AccountType.LEGACY);
	}

	/**
	 * Switches the session. name == null switches back to the main account. If you are on a multiplayer
	 * server, it reconnects to the same server with the new account. Returns the new username or null on failure.
	 */
	public static String switchTo(String name) {
		MinecraftClient mc = MinecraftClient.getInstance();
		Session s = name == null ? mainSession : offline(name);
		ServerInfo server = mc.getCurrentServerEntry();
		boolean reconnect = mc.world != null && server != null && !mc.isInSingleplayer();
		try {
			((MinecraftClientAccessor) mc).testclient$setSession(s);
		} catch (RuntimeException e) {
			return null;
		}
		if (reconnect) {
			mc.world.disconnect();
			mc.disconnect();
			ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), mc, ServerAddress.parse(server.address), server, false, null);
		}
		return s.getUsername();
	}
}
