package com.threadgl;

import net.fabricmc.api.ClientModInitializer;

public class threadGL implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("threadGL LOADED");
    }
}
