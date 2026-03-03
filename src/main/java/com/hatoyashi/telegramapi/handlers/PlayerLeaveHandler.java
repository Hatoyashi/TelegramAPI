package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnPlayerDisconnectEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.characters.IsoPlayer;
import zombie.core.raknet.UdpConnection;
import zombie.network.GameServer;
import zombie.network.ServerOptions;

public class PlayerLeaveHandler extends OnPlayerDisconnectEvent {

    @Override
    public void handleEvent(IsoPlayer player, UdpConnection connection) {

        String template = Main.getConfig().getString("playerLeave");
        if (template == null || template.isEmpty()) return;

        String text = template
                .replace("<PLAYER>", connection.username)
                .replace("<CURRENT_PLAYERS>", String.valueOf(GameServer.getPlayers().size()))
                .replace("<MAX_PLAYERS>", String.valueOf(ServerOptions.getInstance().getMaxPlayers()));

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}