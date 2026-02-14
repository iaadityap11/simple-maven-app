package com.example;

public class App {
    
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        App myApp = new App();
        int result = myApp.add(5, 10);
        System.out.println("The sum is: " + result);
    }
}