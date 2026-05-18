package event.interfaces;

import exceptions.DataStructureException;
import simulation.SimulationContext;

import java.time.LocalTime;

public interface IEvent extends Comparable<IEvent> {
    void execute(SimulationContext context) throws DataStructureException;
    LocalTime time();
    default int compareTo(IEvent o) {
        return this.time().compareTo(o.time());
    }
}
