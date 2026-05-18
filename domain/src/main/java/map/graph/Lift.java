package map.graph;

public class Lift extends Edge {
    private final int timeGap;
    private final int capacity;

    public Lift(int startNodeId, int endNodeId, int travelTime, int timeGap, int capacity, int id) {
        super(startNodeId, id, endNodeId, travelTime);
        this.timeGap = timeGap;
        this.capacity = capacity;
    }

    @Override
    public ResultUseEdge use() {
        return new ResultUseEdge(EdgeType.Lift, endNodeId, travelTime, 0);
    }

    public int getCapacity() {
        return capacity;
    }

    public int getTimeGap() {
        return timeGap;
    }
}


