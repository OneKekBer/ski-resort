package io;

import interfaces.io.IOutputProvider;

public class ResortConsoleOutputProvider implements IOutputProvider {
    @Override
    public void print(String msg) {
        System.out.println(msg);
    }
}
