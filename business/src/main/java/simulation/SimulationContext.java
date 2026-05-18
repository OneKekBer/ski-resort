package simulation;

import tracker.ISportsmanTracker;
import decision.interfaces.IDecisionModule;
import event.interfaces.IEventQueue;
import map.Map;
import resort.Resort;
import implementations.CustomQueue;
import interfaces.IQueue;

public class SimulationContext {
    //static data
    private final IEventQueue eventQueue;
    private final IDecisionModule decisionModule;
    private final ISportsmanTracker tracker;
    private final Resort resort;

    //dynamic data
    private final IQueue<Integer>[] liftQueues;
    private final int[] routeWear;
    private final int[] liftWear;

    public SimulationContext(IEventQueue eventQueue, IDecisionModule decisionModule,
                             ISportsmanTracker tracker, Resort resort) {
        this.eventQueue = eventQueue;
        this.decisionModule = decisionModule;
        this.tracker = tracker;
        this.resort = resort;

        Map map = resort.getMap();

        this.routeWear = new int[map.getRoutesCount()];
        this.liftWear = new int[map.getLiftsCount()];
        this.liftQueues = new CustomQueue[map.getLiftsCount()];

        initLiftQueues();
    }

    private void initLiftQueues(){
        for (int i = 0; i < liftQueues.length; i++) {
            liftQueues[i] = new CustomQueue<>();
        }
    }

    public void addRouteWear(int routeId) { routeWear[routeId]++; }
    public void addLiftWear(int liftId) { liftWear[liftId]++; }

    public int[] getRouteWear() { return routeWear; }
    public int[] getLiftWear() { return liftWear; }

    public IQueue<Integer> getLiftQueue(int liftId) { return liftQueues[liftId]; }
    public IEventQueue getEventQueue() {
        return eventQueue;
    }
    public IDecisionModule getDecisionModule() {
        return decisionModule;
    }
    public ISportsmanTracker getTracker() {
        return tracker;
    }
    public Resort getResort() {
        return resort;
    }
}