package app;

import exceptions.DataStructureException;
import interfaces.io.IOutputProvider;
import interfaces.io.IInputProvider;
import tracker.TrackedOnlySportsmanTracker;
import decision.Calculator;
import decision.SimpleDecisionModule;
import event.EventQueue;
import event.converter.LiftToEventConverter;
import event.converter.SportsmanToEventConverter;
import resort.Resort;
import factories.ResortFactory;
import simulation.Simulation;
import simulation.SimulationContext;
import stats.StatisticsReporter;

import java.time.LocalTime;

public class SkiResortApp {
    private static final LocalTime START_TIME = LocalTime.of(9, 0);
    private static final LocalTime END_TIME = LocalTime.of(15, 0);

    private final IInputProvider inputProvider;
    private final IOutputProvider outputProvider;

    public SkiResortApp(IInputProvider inputProvider, IOutputProvider outputProvider) {
        this.inputProvider = inputProvider;
        this.outputProvider = outputProvider;
    }

    public void start() {
        try {
            runSimulation();
        } catch (DataStructureException e) {
            outputProvider.print("Simulation stopped due to data structure error: " + e.getMessage());
        }
    }

    private void runSimulation() throws DataStructureException {
        var tracker = new TrackedOnlySportsmanTracker(outputProvider);
        var reporter = new StatisticsReporter(outputProvider);

        var resort = new ResortFactory(inputProvider).create();

        var decisionModule = new SimpleDecisionModule(new Calculator());
        var eventQueue = new EventQueue();
        var context = new SimulationContext(eventQueue, decisionModule, tracker, resort);

        initializeStartEvents(eventQueue, resort);

        var simulation = new Simulation(context, START_TIME, END_TIME);
        simulation.run();

        reporter.printStats(context.getLiftWear(), context.getRouteWear());
    }

    private void initializeStartEvents(EventQueue queue, Resort resort) throws DataStructureException {
        var lifts = resort.getMap().getLifts();
        var sportsmen = resort.getSportsmen();

        queue.push(LiftToEventConverter.convert(lifts, START_TIME));
        queue.push(SportsmanToEventConverter.convert(sportsmen));
    }
}
