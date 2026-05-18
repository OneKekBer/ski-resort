package interfaces.io;

import map.graph.Lift;
import map.graph.Node;
import map.graph.Route;
import sportsman.Sportsman;

public interface IInputProvider {
    Sportsman[] getSportsmen();
    Node[] getNodes();
    Route[] getRoutes();
    Lift[] getLifts();
}
