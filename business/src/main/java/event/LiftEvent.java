package event;

import event.interfaces.IEvent;
import exceptions.DataStructureException;
import simulation.SimulationContext;

import java.time.LocalTime;

public class LiftEvent implements IEvent {
    private final int liftId;
    private final LocalTime time;

    public LiftEvent(int liftId, LocalTime time) {
        this.liftId = liftId;
        this.time = time;
    }

    @Override
    public void execute(SimulationContext context) throws DataStructureException {
        var map = context.getResort().getMap();
        var tracker = context.getTracker();
        var actionQueue = context.getEventQueue();
        var liftQueue = context.getLiftQueue(liftId);
        var resort = context.getResort();
        var lift = map.getLiftById(liftId);

        int liftCapacity = lift.getCapacity();

        for (int i = 0; i < liftCapacity; ++i) {
            if (liftQueue.isEmpty()) break;

            var sportsmanId = liftQueue.pop();
            var isTracked = resort.getSportsman(sportsmanId).isTracked();

            LocalTime arrivalTime = this.time.plusSeconds(lift.getTravelTime());

            tracker.startLift(arrivalTime, sportsmanId, lift.getId(), isTracked);

            var sportsManEvent = new SportsmanEvent(arrivalTime, sportsmanId, lift.getEndNodeId(), null, liftId);
            actionQueue.push(sportsManEvent);
        }

        LocalTime nextTripTime = this.time.plusSeconds(lift.getTimeGap());
        actionQueue.push(new LiftEvent(liftId, nextTripTime));
    }

    @Override
    public LocalTime time() {
        return time;
    }

}
