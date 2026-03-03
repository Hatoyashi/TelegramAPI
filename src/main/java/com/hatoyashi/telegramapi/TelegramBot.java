package com.hatoyashi.telegramapi;

import com.hatoyashi.telegramapi.handlers.CommandHandler;
import com.hatoyashi.telegramapi.handlers.GroupChatHandler;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public class TelegramBot extends TelegramLongPollingBot {

    private static TelegramBot instance;
    private final String BOT_TOKEN = Main.getConfig().getString("BotToken");
    private final String GROUP_CHAT_ID = Main.getConfig().getString("IdGroup");
    private final String BOT_USER = Main.getConfig().getString("UserBot");

    public TelegramBot() {
        instance = this;

        if (BOT_TOKEN == null || BOT_TOKEN.isEmpty() || BOT_TOKEN.equals("...")) {
            System.err.println("BotToken not set!");
        }

        if (GROUP_CHAT_ID == null || GROUP_CHAT_ID.isEmpty() || GROUP_CHAT_ID.equals("...")) {
            System.err.println("GroupID not set!");
        }
    }

    public static TelegramBot getInstance() {
        return instance;
    }

    @Override
    public String getBotUsername() {
        return BOT_USER;
    }

    @Override
    public String getBotToken() {
        return BOT_TOKEN;
    }

    @Override
    public void onUpdateReceived(Update update) {
        GroupChatHandler.handle(update);
        CommandHandler.handle(update);
    }

    public void sendMessageToGroup(String text, String parseMode) {
        if (text == null || text.isEmpty()) {
            System.err.println("Attempted to send empty Telegram message!");
            return;
        }

        SendMessage message = new SendMessage();
        message.setChatId(GROUP_CHAT_ID);
        message.setText(text);

        if (parseMode != null && !parseMode.isEmpty()) {
            message.setParseMode(parseMode);
        }

        try {
            execute(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendMessageToGroup(String text) {
        sendMessageToGroup(text, null);
    }

    public void sendMessage(String chatId, String text) {
        if (text == null || text.isEmpty()) return;

        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);

        try {
            execute(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}