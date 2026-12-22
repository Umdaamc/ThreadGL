package com.threadgl.threadGL;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;

public class threadGL implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("threadGL LOADED - Hot 20 Boost ON");
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options != null) {
            client.options.getParticles().setValue(ParticlesMode.DECREASED);
            client.options.getGraphicsMode().setValue(0);
            client.options.getEntityShadows().setValue(false);
            client.options.getCloudRenderMode().setValue(0);
        }
    }
}
