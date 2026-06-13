package com.teleportocraft;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;


// Cette annotation permet à NeoForge de trouver automatiquement tes méthodes d'événements
// modid : ton identifiant unique
// bus : Bus.GAME signifie qu'on écoute les événements du monde (logique de jeu)
@EventBusSubscriber(modid = TeleportoCraft.MODID)
public class ChatEventHandler {

    @SubscribeEvent
    public static void onPlayerLogin(PlayerLoggedInEvent event) {

        // 1. On récupère le joueur qui vient de se connecter
        // L'événement contient l'entité (le joueur) qui a déclenché l'action
        var player = event.getEntity();

        // 2. On prépare le message
        // On utilise Component.literal pour créer un texte simple
        // On utilise le formatage de texte de Minecraft (ex: §a pour le vert)
        Component message = Component.literal("§a[Mon Mod] §fBienvenue sur le serveur, " + player.getName().getString() + " !");

        // 3. On envoie le message au joueur
        // sendSystemMessage est utilisé pour envoyer un message "système" que seul le joueur voit
        player.sendSystemMessage(message);
        player.sendSystemMessage(Component.literal("le joueur va commencer la téléportation ! "));
        player.teleportTo(- 10, 56.00000, 5.500);
        System.out.println("INFO : la position du joueur est " +player.getX());
        // Log pour le développeur dans la console (utile pour le débogage)
        System.out.println("INFO : Le joueur " + player.getName().getString() + " a rejoint le monde.");
    }
}