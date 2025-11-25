package com.example.toybank.clients;

import com.example.toybank.domain.Request;
import com.example.toybank.domain.RequestType;
import com.example.toybank.front.FrontSystem;
import java.io.PrintStream;
import java.util.Random;

public class ClientThread extends Thread {
    private final FrontSystem front;
    private final Random random = new Random();

    public ClientThread(String name, FrontSystem front) {
        super(name);
        this.front = front;
    }

    public void run() {
        RequestType type = this.random.nextBoolean() ? RequestType.REPAYMENT : RequestType.CREDIT;
        int amount = 100 + this.random.nextInt(500);
        Request request = new Request(this.getName(), amount, type);
        PrintStream var10000 = System.out;
        String var10001 = request.getClientName();
        var10000.println(var10001 + ": " + request.toString() + " отправлена в банк");
        this.front.put(request);
    }
}