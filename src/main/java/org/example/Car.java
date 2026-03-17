package org.example;

public class Car {
    private String model;
    public static class Engine{
        private int horsePower;

    }
    private Engine spec(){
        return new Engine();
    }

}
