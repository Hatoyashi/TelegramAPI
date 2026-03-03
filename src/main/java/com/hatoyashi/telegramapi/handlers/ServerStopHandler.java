package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnServerShutdownEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;

public class ServerStopHandler extends OnServerShutdownEvent {

    @Override
    public void handleEvent() {

        String text = Main.getConfig().getString("stopServer");
        if (text == null || text.isEmpty()) return;

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}