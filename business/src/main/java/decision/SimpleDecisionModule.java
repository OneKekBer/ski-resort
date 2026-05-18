package decision;

import decision.interfaces.IDecisionModule;
import decision.interfaces.IEdgeAttractivenessCalculator;
import exceptions.DataStructureException;
import map.graph.Edge;
import map.Map;
import map.graph.Route;
import interfaces.IList;

import java.util.Random;

public class SimpleDecisionModule implements IDecisionModule {
    record RouteInfo(Edge edge, double attractiveness){}

    private final Random randomGenerator;
    private final IEdgeAttractivenessCalculator calculator;

    public SimpleDecisionModule(IEdgeAttractivenessCalculator calculator) {
        this.calculator = calculator;
        this.randomGenerator = new Random();
    }

    private Edge getRandomChosenEdge(Map map, int currentNodeId){
        var edgesCount = map.getNodeEdgesCount(currentNodeId);
        var randomEdgeId = randomGenerator.nextInt(edgesCount);
        return map.getEdgeByLocalId(currentNodeId, randomEdgeId);
    }

    private Edge getCalculatedChosenEdge(DecisionData data) throws DataStructureException {
        var localBestRoute = getBestRoute(data, data.map().getNodeRoutes(data.currentNodeId()));

        var lifts = data.map().getNodeLifts(data.currentNodeId());

        for(var lift : lifts){
            var temp = getBestRoute(data, data.map().getNodeRoutes(lift.getEndNodeId()));
            if (temp.attractiveness() > localBestRoute.attractiveness()) {
                localBestRoute = new RouteInfo(lift, temp.attractiveness());
            }
        }

        if(localBestRoute.edge() == null){
            return lifts.getFirst();
        }

        return localBestRoute.edge();
    }

    private RouteInfo getBestRoute(DecisionData data, IList<Route> routes) {
        Edge bestEdge = null;
        double maxScore = -1.0;

        int index = 0;
        for(var route : routes){
            var routesWear = data.routesWear();
            double score = calculator.calculate(data.sportsman(), routesWear[index++], route);

            if (score > maxScore) {
                maxScore = score;
                bestEdge = route;
            }
        }

        return new RouteInfo(bestEdge, maxScore);
    }

    @Override
    public Decision makeDecision(DecisionData data) throws DataStructureException {
        var isRandom = randomGenerator.nextDouble() < data.sportsman().getRandomCoefficient();

        var chosenEdge = isRandom ? getRandomChosenEdge(data.map(), data.currentNodeId())
                : getCalculatedChosenEdge(data);

        var info = chosenEdge.use();

        return new Decision(info.time(), info.nodeId(), info.type(), chosenEdge.getId());
    }
}
