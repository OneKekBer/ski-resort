package decision;

import map.Map;
import sportsman.Sportsman;

public record DecisionData(
        Sportsman sportsman,
        Map map,
        int currentNodeId,
        int[] routesWear
) {}