package dev.mrshawn.pokeblocks.utils;

import net.minecraft.server.MinecraftServer;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber
public class ServerHandler {

	private static MinecraftServer server;

	@SubscribeEvent
	public static void onServerStarted(ServerStartedEvent event) {
		server = event.getServer();
	}

	public static void broadcast(String message) {
		if (server == null) return;
		server.getPlayerList().broadcastSystemMessage(Component.literal(message), false);
	}

	public static void broadcast(String message, ChatFormatting formatting) {
		if (server == null) return;
		server.getPlayerList().broadcastSystemMessage(Component.literal(message).withStyle(formatting), false);
	}

}
