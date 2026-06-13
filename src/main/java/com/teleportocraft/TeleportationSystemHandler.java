package com.teleportocraft;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.server.level.ServerPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
@EventBusSubscriber(modid = TeleportoCraft.MODID)
public class TeleportationSystemHandler {
    private static Event playerStatus;

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerLoggedInEvent event) {
        var player = event.getEntity();
        playerStatus = player;
    }
    @SubscribeEvent
    public static  double getServerDays(ServerStartingEvent event){
        var server = event.getServer();
        while(player){

        };
        System.out.println("INFO : voici le status du server : " + server);
        return 24;
    }
}
