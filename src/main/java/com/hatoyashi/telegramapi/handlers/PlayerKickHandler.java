package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnPlayerKickEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.core.raknet.UdpConnection;

public class PlayerKickHandler extends OnPlayerKickEvent {

    @Override
    public void handleEvent(UdpConnection connection, String adminName, String reason) {

        String template = Main.getConfig().getString("playerKick");

        if (template == null || template.isEmpty()) return;

        String text = template
                .replace("<ADMIN>", adminName)
                .replace("<REASON>", reason)
                .replace("<PLAYER>", connection.username);

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}
