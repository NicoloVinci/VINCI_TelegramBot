package com.scuola.telegram;

import com.scuola.telegram.bot.MyAmazingBot;
import com.scuola.telegram.config.ConfigurationManager;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;


public class Main {
    static void main() {
        String botToken = ConfigurationManager.getInstance().getBotToken();
        try (TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()) {
            botsApplication.registerBot(botToken, new MyAmazingBot(botToken));
            System.out.println("MyAmazingBot successfully started!");
            Thread.currentThread().join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}