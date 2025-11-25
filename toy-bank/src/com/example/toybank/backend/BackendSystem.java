package com.example.toybank.backend;

import com.example.toybank.domain.Request;
import com.example.toybank.domain.RequestType;

public class BackendSystem {
    private int balance;

    public BackendSystem(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized int getBalance() {
        return balance;
    }

    public synchronized void process(Request request, String nameHandler) {
        if (request.getType() == RequestType.REPAYMENT) {
            balance += request.getAmount();
            System.out.println("Бэк система: " + request.toString() + " УСПЕШНО ВЫПОЛНЕНА. Получена от " + nameHandler + ". Баланс банка: " + getBalance());
        } else if (request.getType() == RequestType.CREDIT){
            if (balance >= request.getAmount()) {
                balance -= request.getAmount();
                System.out.println("Бэк система: " + request.toString() + " УСПЕШНО ВЫПОЛНЕНА. Получена от " + nameHandler + ". Баланс банка: " + getBalance());
            } else {
                System.out.println("Бэк система: " + request.toString() + " НЕ ВЫПОЛНЕНА. Получена от " + nameHandler + ". Сумма больше ьаланса банка. Баланс банка: " + getBalance());
            }
        }
    }
}