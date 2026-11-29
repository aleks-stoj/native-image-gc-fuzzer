package main;

import serialization.EventDeserializer;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: application <filename>");
            return;
        }

        EventDeserializer deserializer = new EventDeserializer();
    }
}
