package decisionModule;

import map.Map;
import resort.Sportsman;

public interface IDecisionModule {
    Decision makeDecision(Sportsman sportsman, Map map, int currentNodeId);
}
