abstract class Edge {
    private final int startNodeId;
    private final int endNodeId;
    private final int travelTime;

    protected Edge(int startNodeId, int endNodeId, int travelTime) {
        this.startNodeId = startNodeId;
        this.endNodeId = endNodeId;
        this.travelTime = travelTime;
    }
}

public class Lift extends Edge {
    private final int timeGap;
    private final int capacity;

    protected Lift(int startNodeId, int endNodeId, int travelTime, int timeGap, int capacity) {
        super(startNodeId, endNodeId, travelTime);
        this.timeGap = timeGap;
        this.capacity = capacity;
    }


}


