package com.hatoyashi.telegramapi.handlers;

import com.avrix.events.OnCharacterDeathEvent;
import com.hatoyashi.telegramapi.Main;
import com.hatoyashi.telegramapi.TelegramBot;
import zombie.characters.IsoGameCharacter;
import zombie.characters.IsoPlayer;

public class PlayerDeathHandler extends OnCharacterDeathEvent {

    @Override
    public void handleEvent(IsoGameCharacter character) {

        if (!(character instanceof IsoPlayer player)) return;

        String template;
        String text;

        if (character.getAttackedBy() instanceof IsoPlayer killer) {
            template = Main.getConfig().getString("playerDeathBattle");
            if (template == null || template.isEmpty()) return;

            text = template
                    .replace("<PLAYER>", player.getDisplayName())
                    .replace("<ENEMY>", killer.getDisplayName());
        } else {
            template = Main.getConfig().getString("playerDeath");
            if (template == null || template.isEmpty()) return;

            text = template
                    .replace("<PLAYER>", player.getDisplayName());
        }

        TelegramBot.getInstance().sendMessageToGroup(text, "HTML");
    }
}