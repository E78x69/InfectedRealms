package com.infecteRrealms;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class InfectedRealms implements ModInitializer {
    @Override
    public void onInitialize() {
        System.out.println("Infected Realms загружен!");

        // Тестовое сообщение в чат при входе
        ServerTickEvents.START_SERVER_TICK.register(server -> {
            if (server.getTicks() == 100) { // через ~5 секунд
                server.getPlayerManager().getPlayerList().forEach(player -> {
                    player.sendMessage(Text.literal("§aInfected Realms активен!"), false);
                });
            }
        });
    }
}
