package decision;

import decision.interfaces.IEdgeAttractivenessCalculator;
import map.graph.Route;
import sportsman.Sportsman;

public class Calculator implements IEdgeAttractivenessCalculator {
    public double calculate(Sportsman sportsman, int routeWear, Route route){
        double diffMatch = calculateDifficultyMatch(sportsman, route);
        double wearMatch = calculateRouteWear(route, routeWear);

        return sportsman.getWeightDifficulty() * diffMatch +
                sportsman.getWeightCondition() * wearMatch;
    }

    private double calculateRouteWear(Route route, int routeWear) {
        double bt = route.getBaseAttractiveness();
        double durability = route.getDurability();

        return bt + (1.0 - bt) * Math.pow(durability, routeWear);
    }

    private double calculateDifficultyMatch(Sportsman sportsman, Route route){
        int pt = route.getDifficultyLevel();
        int pn = sportsman.getSkillLevel();

        if (pt >= pn + 5) {
            return 0.0;
        } else if (pn + 5 > pt && pt >= pn) {
            return 1.0 - ((double) (pt - pn) / 5.0);
        } else {
            return Math.max(0.2, 1.0 - ((double) (pn - pt) / 7.0));
        }
    }
}
