package com.example.toybank.app;

import com.example.toybank.backend.BackendSystem;
import com.example.toybank.clients.ClientThread;
import com.example.toybank.config.BankConfig;
import com.example.toybank.front.FrontSystem;
import com.example.toybank.handlers.HandlerThread;

public class ToyBankApplication {
    public static void main(String[] args) {
        System.out.println("__________________________________________________Игрушечный банк__________________________________________________");

        BankConfig config = new BankConfig();
        FrontSystem front = new FrontSystem();
        BackendSystem backend = new BackendSystem(config.getInitialBalance());

        // Создаём и запускаем обработчиков
        HandlerThread[] handlers = new HandlerThread[config.getHandlersCount()];
        for (int i = 0; i < handlers.length; i++) {
            handlers[i] = new HandlerThread("Обработчик заявок №" + (i + 1), front, backend);
            handlers[i].start();
        }

        // Создаём и запускаем клиентов
        ClientThread[] clients = new ClientThread[config.getClientsCount()];
        for (int i = 0; i < clients.length; i++) {
            clients[i] = new ClientThread("Клиент №" + (i + 1), front);
            clients[i].start();
        }

//        // Ждём завершения клиентов
//        for (ClientThread client : clients) {
//            try {
//                client.join(); // Заставляет текущий поток ждать, пока другой поток не завершится
//            } catch (InterruptedException ignored) {}
//        }
    }
}