import actionQueue.ActionQueue;
import decisionModule.SimpleDecisionModule;
import resort.ResortFactory;
import simulation.Simulation;

import java.util.Scanner;

public class Main {
    public static void main() {
        var actionQueue = new ActionQueue();
        var decisionModule = new SimpleDecisionModule();
        var inputProvider = new ResortConsoleInputProvider(new Scanner(System.in));

        var resort = new ResortFactory(inputProvider).create();

        var simulation = new Simulation(actionQueue, decisionModule, resort);
        simulation.run();
    }
}
