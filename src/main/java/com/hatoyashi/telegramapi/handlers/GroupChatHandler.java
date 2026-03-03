package com.hatoyashi.telegramapi.handlers;

import com.avrix.utils.ChatUtils;
import com.hatoyashi.telegramapi.Main;
import org.telegram.telegrambots.meta.api.objects.Update;

public class GroupChatHandler {

    private static final String URL_REGEX = "(https?://\\S+|www\\.\\S+)";
    private static final String EMOJI_REGEX = "[\\p{So}\\p{Cn}]";
    private static final String INVISIBLE_CHARS = "[\u115F\u1160\u3164\u200B\uFEFF]"; // невидимые символы

    public static void handle(Update update) {

        if (update == null || !update.hasMessage() || !update.getMessage().hasText()) return;

        String template = Main.getConfig().getString("gameMessage");
        if (template == null || template.isEmpty()) return;

        String username = update.getMessage().getFrom().getUserName();
        if (username == null || username.isEmpty()) {
            username = update.getMessage().getFrom().getFirstName();
        }

        // Получаем текст и убираем ссылки
        String message = update.getMessage().getText().replaceAll(URL_REGEX, "");

        // Убираем команды
        if (message.startsWith("/")) return;

        // Убираем эмодзи
        message = message.replaceAll(EMOJI_REGEX, "");

        // Убираем невидимые символы
        message = message.replaceAll(INVISIBLE_CHARS, "");

        // Проверяем, что сообщение не пустое
        if (message.trim().isEmpty()) return;

        // Формируем текст для группы
        String text = template
                .replace("<NICKNAME>", username)
                .replace("<MESSAGE>", message)
                .replace("<SPACE>", ChatUtils.SPACE_SYMBOL);

        ChatUtils.sendMessageToAll(text);
        System.out.println(username + ": " + message);
    }
}