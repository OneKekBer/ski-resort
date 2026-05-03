package map;

import utils.IList;

//do i need array for just routes and lifts >
public class Map {
    private final Node[] nodes;
    private final Lift[] lifts;
    private final Route[] routes;
    private IList<Edge>[] edges;

    public Map(Node[] nodes, Lift[] lifts, Route[] routes) {
        this.nodes = nodes;
        this.lifts = lifts;
        this.routes = routes;
        initEdges(); // TODO: please do smth with that
    }

    private void initEdges() {
        for (var lift : lifts) {
            edges[lift.getStartNodeId()].push(lift);
        }
        for (var route : routes) {
            edges[route.getStartNodeId()].push(route);
        }
    }

    public Edge[] getNodeEdges(int nodeId) {
        return null;
    }
}
