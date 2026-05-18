package stats;

import interfaces.io.IOutputProvider;

public class StatisticsReporter {
    private final IOutputProvider outputProvider;

    public StatisticsReporter(IOutputProvider outputProvider) {
        this.outputProvider = outputProvider;
    }

    public void printStats(int[] liftCount, int[] routeCount) {
        outputProvider.print("ZUŻYCIE WYCIĄGÓW");
        for (int i = 0; i < liftCount.length; i++) {
            outputProvider.print(String.format("Wyciąg %d: %d przejazdów", i, liftCount[i]));
        }

        outputProvider.print("ZUŻYCIE TRAS");
        for (int i = 0; i < routeCount.length; i++) {
            outputProvider.print(String.format("Trasa %d: %d zjazdów", i, routeCount[i]));
        }
    }
}