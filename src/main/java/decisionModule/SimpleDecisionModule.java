package decisionModule;

import map.Edge;
import map.Map;
import resort.Sportsman;

import java.util.Random;

public class SimpleDecisionModule implements IDecisionModule {
    private final Random randomGenerator;

    public SimpleDecisionModule() {
        this.randomGenerator = new Random();
    }

    // TODO: maybe stack overflow but wątpie
    private Decision decide(Sportsman sportsman, Map map, int currentNodeId, int timeAcc){
        // random
        Edge[] edges = map.getNodeEdges(currentNodeId);
        var chosenEdgeId = randomGenerator.nextInt(edges.length);
        var chosenEdge = edges[chosenEdgeId];

        var info = chosenEdge.use();

        if(info.isLift()){
            return decide(sportsman, map, info.nodeId(), timeAcc + info.time());
        }

        return new Decision(info.nodeId(), timeAcc + info.time());
    }

    @Override
    public Decision makeDecision(Sportsman sportsman, Map map, int currentNodeId){
        return decide(sportsman, map, currentNodeId, 0);
    }
}
