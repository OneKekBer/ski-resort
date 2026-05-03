package map;

public class Lift extends Edge {
    private final int timeGap;
    private final int capacity;

    public Lift(int startNodeId, int endNodeId, int travelTime, int timeGap, int capacity) {
        super(startNodeId, endNodeId, travelTime);
        this.timeGap = timeGap;
        this.capacity = capacity;
    }

    @Override
    public ResultUseEdge use() {
        return new ResultUseEdge(true, endNodeId, travelTime);
    }
}


