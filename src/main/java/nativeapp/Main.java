package nativeapp;

import serialization.EventDeserializer;

import java.io.IOException;

public class Main {
    static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.err.println("Usage: application <filename>");
            return;
        }

        EventDeserializer deserializer = new EventDeserializer();
        deserializer.deserializeEvents(args[0]);
    }
}
