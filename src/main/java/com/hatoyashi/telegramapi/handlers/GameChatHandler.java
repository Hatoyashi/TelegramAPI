package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnChatMessageProcessedEvent;
import com.avrix.utils.ChatUtils;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.chat.ChatBase;
import zombie.chat.ChatMessage;
import zombie.network.chat.ChatType;

public class GameChatHandler extends OnChatMessageProcessedEvent {

    private static final String URL_REGEX = "(https?://\\S+|www\\.\\S+)";

    @Override
    public void handleEvent(ChatBase chatBase, ChatMessage chatMessage) {

        if (chatBase.getType() != ChatType.general) return;

        String template = Main.getConfig().getString("groupMessage");
        if (template == null || template.isEmpty()) return;

        String message = chatMessage.getText()
                .trim()
                .replace("@", "")
                .replaceAll(URL_REGEX, "");

        String text = template
                .replace("<NICKNAME>", chatMessage.getAuthor())
                .replace("<MESSAGE>", message)
                .replace("<SPACE>", ChatUtils.SPACE_SYMBOL);

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}