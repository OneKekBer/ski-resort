package map;

public abstract class Edge {
    private final int startNodeId;
    protected final int endNodeId;
    protected final int travelTime;

    protected Edge(int startNodeId, int endNodeId, int travelTime) {
        this.startNodeId = startNodeId;
        this.endNodeId = endNodeId;
        this.travelTime = travelTime;
    }

    public abstract ResultUseEdge use();
    protected int getStartNodeId() {
        return startNodeId;
    }
}
