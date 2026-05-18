package map.graph;

public class Route extends Edge {
    private final int difficultyLevel;
    private final double baseAttractiveness;
    private final double durability;

    public Route(int startNodeId, int endNodeId, int travelTime, int difficultyLevel, double baseAttractiveness, double durability, int id) {
        super(startNodeId, id, endNodeId, travelTime);
        this.difficultyLevel = difficultyLevel;
        this.baseAttractiveness = baseAttractiveness;
        this.durability = durability;
    }

    @Override
    public ResultUseEdge use() {
        return new ResultUseEdge(EdgeType.Route, endNodeId, travelTime, 0);
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    public double getBaseAttractiveness() {
        return baseAttractiveness;
    }

    public double getDurability() {
        return durability;
    }
}