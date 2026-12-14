package com.scuola.telegram;

import com.scuola.telegram.bot.MyAmazingBot;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

public class Main {
    public static void main(String[] args) {
        String botToken = "9105591680:AAEuSGpDXHU6Jg_o9SzWWnzvnS9XQmn-ZtM"; // Replace with your bot token using BotFather from Telegram

        try (TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()) {
            botsApplication.registerBot(botToken, new MyAmazingBot());
            System.out.println("Bot avviato!");
            Thread.currentThread().join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}