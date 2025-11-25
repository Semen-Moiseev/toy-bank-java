package com.example.toybank.domain;

public class Request {
    private final String clientName;
    private final int amount;
    private final RequestType type;

    public Request(String clientName, int amount, RequestType type) {
        this.clientName = clientName;
        this.amount = amount;
        this.type = type;
    }

    public String getClientName() {
        return this.clientName;
    }

    public int getAmount() {
        return this.amount;
    }

    public RequestType getType() {
        return this.type;
    }

    public String toString() {
        String var10000 = this.clientName;
        return "Заявка{clientName='" + var10000 + "', amount=" + this.amount + ", requestType=" + String.valueOf(this.type) + "}";
    }
}