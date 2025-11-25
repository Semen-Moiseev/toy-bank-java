package com.example.toybank.handlers;

import com.example.toybank.backend.BackendSystem;
import com.example.toybank.domain.Request;
import com.example.toybank.front.FrontSystem;

public class HandlerThread extends Thread {
    private final FrontSystem front;
    private final BackendSystem backend;

    public HandlerThread(String name, FrontSystem front, BackendSystem backend) {
        super(name);
        this.front = front;
        this.backend = backend;
    }

    @Override
    public void run() {
        while (true) {
            Request request = front.take();
            System.out.println(Thread.currentThread().getName() + ": " + " Получена заявка на обработку по клиенту - " + request.getClientName());
            backend.process(request, Thread.currentThread().getName());
        }
    }
}