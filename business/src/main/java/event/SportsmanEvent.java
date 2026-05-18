package event;

import decision.DecisionData;
import event.interfaces.IEvent;
import exceptions.DataStructureException;
import map.graph.EdgeType;
import simulation.SimulationContext;

import java.time.LocalTime;

public class SportsmanEvent implements IEvent {
    private final LocalTime time;
    private final int sportsmanId;
    private final int currentNodeId;
    private final Integer arrivedViaRouteId; // nullable
    private final Integer arrivedViaLiftId; // nullable

    public SportsmanEvent(LocalTime time, int sportsmanId, int currentNodeId, Integer arrivedViaRouteId, Integer arrivedViaLiftId) {
        this.time = time;
        this.sportsmanId = sportsmanId;
        this.currentNodeId = currentNodeId;
        this.arrivedViaRouteId = arrivedViaRouteId;
        this.arrivedViaLiftId = arrivedViaLiftId;
    }

    @Override
    public void execute(SimulationContext context) throws DataStructureException {
        var resort = context.getResort();
        var tracker = context.getTracker();
        var decisionModule = context.getDecisionModule();

        var map = resort.getMap();
        var sportsman = resort.getSportsman(this.sportsmanId);

        //tracker sportowiec konczyl trase/skonczyl wyciag
        if (this.arrivedViaRouteId != null) {
            context.addRouteWear(arrivedViaRouteId);
            tracker.endRoute(this.time, this.sportsmanId, this.arrivedViaRouteId, sportsman.isTracked());
        } else if (this.arrivedViaLiftId != null) {
            context.addLiftWear(arrivedViaLiftId);
            tracker.endLift(this.time, this.sportsmanId, this.arrivedViaLiftId, sportsman.isTracked());
        }

        var decisionData = new DecisionData(sportsman, map, this.currentNodeId, context.getRouteWear());
        var decision = decisionModule.makeDecision(decisionData);
        if (decision.edgeType() == EdgeType.Lift) {
            //tracker ustawia sie w kolejce
            tracker.queueForLift(this.time, this.sportsmanId, decision.edgeId(), sportsman.isTracked());
            var liftQueue = context.getLiftQueue(decision.edgeId());
            liftQueue.push(this.sportsmanId);
            return;
        }

        //tracker sportowiec zaczyna zjazd
        tracker.startRoute(this.time, this.sportsmanId, decision.edgeId(), sportsman.isTracked());

        var newEvent = new SportsmanEvent(
                this.time.plusSeconds(decision.secondsToEnd()),
                this.sportsmanId,
                decision.newCurrentNode(),
                decision.edgeId(),
                null
        );

        context.getEventQueue().push(newEvent);
    }

    @Override
    public LocalTime time() {
        return time;
    }
}