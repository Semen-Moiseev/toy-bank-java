package com.example.toybank.front;

import com.example.toybank.domain.Request;
import java.util.LinkedList;
import java.util.Queue;

public class FrontSystem {
    private final Queue<Request> queue = new LinkedList();
    private final int capacity = 2;

    public FrontSystem() {
    }

    public synchronized void put(Request request) {
        while(this.queue.size() >= 2) {
            try {
                this.wait();
            } catch (InterruptedException var3) {
            }
        }

        this.queue.add(request);
        this.notifyAll();
    }

    public synchronized Request take() {
        while(this.queue.isEmpty()) {
            try {
                this.wait();
            } catch (InterruptedException var2) {
            }
        }

        Request req = (Request)this.queue.poll();
        this.notifyAll();
        return req;
    }
}