package map;

public class Route extends Edge {
    private final int difficultyLevel;
    private final double baseAttractiveness;
    private final double durability;

    public Route(int startNodeId, int endNodeId, int travelTime, int difficultyLevel, double baseAttractiveness, double durability) {
        super(startNodeId, endNodeId, travelTime);
        this.difficultyLevel = difficultyLevel;
        this.baseAttractiveness = baseAttractiveness;
        this.durability = durability;
    }

    @Override
    public ResultUseEdge use() {
        return new ResultUseEdge(false, endNodeId, travelTime);
    }
}