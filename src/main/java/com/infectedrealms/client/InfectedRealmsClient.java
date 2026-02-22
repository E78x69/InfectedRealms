package com.infectedrealms.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class InfectedRealmsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(this::renderSanityBar);
    }

    private void renderSanityBar(DrawContext context, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();

        // Sanity бар (top-left, пока просто 100%)
        int barX = 10;
        int barY = 10;
        context.fill(barX, barY, barX + 100, barY + 10, 0xFF000000); // фон
        context.fill(barX, barY, barX + 100, barY + 10, 0xFF00FF00); // заполнение (зелёный)
        context.drawText(client.textRenderer, Text.literal("Sanity: 100%"), barX, barY - 12, 0xFFFFFF, true);
    }
}