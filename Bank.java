package com.ncu;
abstract class Bank {
    abstract void getBalance(int num);
}

class BankA extends Bank {
    void getBalance(int num) {
        System.out.println("BankA Balance = " + num);
    }
}

class BankB extends Bank {
    void getBalance(int num) {
        System.out.println("BankB Balance = " + num);
    }
}

class BankC extends Bank {
    void getBalance(int num) {
        System.out.println("BankC Balance = " + num);
    }
}

public class Bank1 {
    public static void main(String[] args) {

        BankA b1 = new BankA();
        BankB b2 = new BankB();
        BankC b3 = new BankC();

        b1.getBalance(100);
        b2.getBalance(150);
        b3.getBalance(200);
    }
}
