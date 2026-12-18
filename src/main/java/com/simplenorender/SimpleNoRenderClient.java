package com.simplenorender;
import net.fabricmc.api.ClientModInitializer;
public class SimpleNoRenderClient implements ClientModInitializer {
    @Override public void onInitializeClient() { SimpleNoRenderConfig.load(); }
}
