package resort;

import map.Lift;
import map.Node;
import map.Route;

public interface IInputProvider {
    Sportsman[] getSportsmen();
    Node[] getNodes();
    Route[] getRoutes();
    Lift[] getLifts();
}
