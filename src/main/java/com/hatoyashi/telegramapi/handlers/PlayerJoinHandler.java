package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnPlayerFullyConnectedEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.core.raknet.UdpConnection;
import zombie.network.GameServer;
import zombie.network.ServerOptions;

import java.nio.ByteBuffer;

public class PlayerJoinHandler extends OnPlayerFullyConnectedEvent {

    @Override
    public void handleEvent(ByteBuffer data, UdpConnection connection, String username) {

        String template = Main.getConfig().getString("playerJoin");
        if (template == null || template.isEmpty()) return;

        String text = template
                .replace("<PLAYER>", connection.username)
                .replace("<CURRENT_PLAYERS>", String.valueOf(GameServer.getPlayers().size()))
                .replace("<MAX_PLAYERS>", String.valueOf(ServerOptions.getInstance().getMaxPlayers()));

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}