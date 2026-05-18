package map.graph;

public abstract class Edge {
    private final int startNodeId;
    protected final int id;
    protected final int endNodeId;
    protected final int travelTime;

    protected Edge(int startNodeId, int id, int endNodeId, int travelTime) {
        this.startNodeId = startNodeId;
        this.id = id;
        this.endNodeId = endNodeId;
        this.travelTime = travelTime;
    }

    public abstract ResultUseEdge use();
    public int getId() { return id; }
    public int getTravelTime() { return travelTime; }
    public int getStartNodeId() {
        return startNodeId;
    }
    public int getEndNodeId() {
        return endNodeId;
    }
}
