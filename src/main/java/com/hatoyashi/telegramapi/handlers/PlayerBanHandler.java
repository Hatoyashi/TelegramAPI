package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnPlayerBanEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.core.raknet.UdpConnection;

public class PlayerBanHandler extends OnPlayerBanEvent {

    @Override
    public void handleEvent(UdpConnection connection, String adminName, String reason) {

        String template = Main.getConfig().getString("playerBan");

        if (template == null || template.isEmpty()) return;

        String text = template
                .replace("<ADMIN>", adminName)
                .replace("<REASON>", reason)
                .replace("<PLAYER>", connection.username);

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}