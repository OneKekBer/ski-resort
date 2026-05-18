package simulation;

import exceptions.DataStructureException;

import java.time.LocalTime;

public class Simulation {
    private final SimulationContext context;
    private LocalTime currentTime;
    private final LocalTime endTime;

    public Simulation(SimulationContext context, LocalTime startTime, LocalTime endTime) {
        this.context = context;
        this.currentTime = startTime;
        this.endTime = endTime;
    }

    public void run() throws DataStructureException {
        var eventQueue = context.getEventQueue();
        while(true) {
            var event = eventQueue.pop();
            if (event.time().compareTo(endTime) >= 0) break;
            this.currentTime = event.time();
            event.execute(context);
        }
    }
}
