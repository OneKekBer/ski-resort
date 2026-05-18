package decision.interfaces;

import map.graph.Route;
import sportsman.Sportsman;

public interface IEdgeAttractivenessCalculator{
    public double calculate(Sportsman sportsman, int routeWear, Route route);
}
