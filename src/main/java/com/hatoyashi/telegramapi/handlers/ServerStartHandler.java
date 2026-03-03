package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnServerInitializeEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;

public class ServerStartHandler extends OnServerInitializeEvent {

    @Override
    public void handleEvent() {

        String text = Main.getConfig().getString("startServer");
        if (text == null || text.isEmpty()) return;

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}