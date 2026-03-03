package com.hatoyashi.telegramapi;

import com.avrix.events.EventManager;
import com.avrix.plugin.Metadata;
import com.avrix.plugin.Plugin;
import com.avrix.utils.YamlFile;
import com.hatoyashi.telegramapi.handlers.*;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class Main extends Plugin {
    private static Main instance;
    private TelegramBot bot;

    public Main(Metadata metadata) {
        super(metadata);
    }

    @Override
    public void onInitialize() {
        instance = this;
        loadDefaultConfig();

        try {
            bot = new TelegramBot();

            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);

        } catch (Exception e) {
            e.printStackTrace();
        }
        EventManager.addListener(new ServerStartHandler());
        EventManager.addListener(new ServerStopHandler());
        EventManager.addListener(new PlayerJoinHandler());
        EventManager.addListener(new PlayerLeaveHandler());
        EventManager.addListener(new PlayerDeathHandler());
        EventManager.addListener(new GameChatHandler());
        EventManager.addListener(new PlayerBanHandler());
        EventManager.addListener(new PlayerKickHandler());
    }

    public static Main getInstance() {
        return instance;
    }

    public static YamlFile getConfig() {
        return instance.getDefaultConfig();
    }
}