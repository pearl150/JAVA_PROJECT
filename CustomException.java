package com.ncu;

class MyException extends Exception {
    String message;

    MyException(String msg) {
        this.message = msg;
    }

    void printMessage() {
        System.out.println("Stored Message: " + message);
    }
}

public class CustomException{
    public static void main(String[] args) {
        try {
            throw new MyException("This is my custom exception");
        } catch (MyException e) {
            e.printMessage();
        }
    }
}