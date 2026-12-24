package com.vesperxl.gtnhplanner;

import net.minecraft.client.settings.KeyBinding;

import org.lwjgl.input.Keyboard;

import com.cleanroommc.modularui.factory.ClientGUI;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;

public class ClientProxy extends CommonProxy {

    private static final KeyBinding OPEN_KEY = new KeyBinding(
        "key.gtnhplanner.open",
        Keyboard.KEY_F8,
        "key.categories.gtnhplanner");

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        GtnhPlanner.LOG.info("Client starting");
        ClientRegistry.registerKeyBinding(OPEN_KEY);
        FMLCommonHandler.instance()
            .bus()
            .register(this);
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (OPEN_KEY.isPressed()) {
            ClientGUI.open(new PlannerScreen());
        }
    }
}
