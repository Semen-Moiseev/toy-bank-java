package com.example.toybank.config;

public class BankConfig {
    public BankConfig() {
    }

    public int getInitialBalance() {
        return 1000;
    }

    public int getClientsCount() {
        return 5;
    }

    public int getHandlersCount() {
        return 2;
    }
}