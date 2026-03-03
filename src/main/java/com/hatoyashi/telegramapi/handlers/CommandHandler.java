package com.hatoyashi.telegramapi.handlers;

import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import zombie.characters.IsoPlayer;
import zombie.network.GameServer;
import zombie.network.ServerOptions;

import java.util.List;

public class CommandHandler {

    public static void handle(Update update) {

        String messageText = update.getMessage().getText();
        String chatId = update.getMessage().getChatId().toString();
        String botUsername = TelegramBot.getInstance().getBotUsername().toLowerCase();

        String groupId = Main.getConfig().getString("IdGroup");

        boolean isPrivateChat = update.getMessage().getChat().isUserChat();
        boolean isConfiguredGroup = chatId.equals(groupId);

        if (!isPrivateChat && !isConfiguredGroup) {
            return;
        }

        if (!messageText.startsWith("/")) {
            return;
        }

        String[] args = messageText.split(" ", 2);
        String command = args[0].toLowerCase();

        if (command.contains("@")) {

            String[] cmdParts = command.split("@");

            if (!cmdParts[1].equals(botUsername)) {
                return;
            }

            command = cmdParts[0];
        }

        String template = Main.getConfig().getString("commandPlayers");
        if (template == null || template.isEmpty()) return;

        String text = template
                .replace("<MAX_PLAYERS>", String.valueOf(ServerOptions.getInstance().getMaxPlayers()))
                .replace("<CURRENT_PLAYERS>", String.valueOf(GameServer.udpEngine == null ? 0 : GameServer.getPlayers().size()));

        switch (command) {

            case "/start":
                TelegramBot.getInstance().sendMessage(chatId,
                        "Hi");
                break;

            case "/players":

                if (GameServer.udpEngine == null || GameServer.getPlayers().isEmpty()) {
                    TelegramBot.getInstance().sendMessage(chatId,
                            Main.getConfig().getString("commandNoPlayers"));
                    return;
                }

                List<IsoPlayer> players = GameServer.getPlayers();

                StringBuilder playerList = new StringBuilder();
                for (IsoPlayer player : players) {
                    playerList.append("- ")
                            .append(player.getUsername())
                            .append("\n");
                }

                String message = text + "\n\n" + playerList;

                TelegramBot.getInstance().sendMessage(chatId, message);
                break;
        }
    }
}