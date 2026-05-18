package main;

import io.ResortConsoleOutputProvider;
import io.ResortConsoleInputProvider;
import app.SkiResortApp;

public class Main {
    public static void main() {
        var inputProvider = new ResortConsoleInputProvider();
        var outputProvider = new ResortConsoleOutputProvider();

        var app = new SkiResortApp(inputProvider, outputProvider);
        app.start();
    }
}
