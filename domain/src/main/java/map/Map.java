package map;

import exceptions.NullElementException;
import map.graph.*;
import interfaces.IList;
import implementations.LinkedList;

// handles all graph activities
// contains static data
public class Map {
    private final Node[] nodes;
    private final Lift[] lifts;
    private final Route[] routes;

    private final IList<Route>[] nodeRoutes;
    private final IList<Lift>[] nodeLifts;
    private Edge[][] allNodeEdges;

    public Map(Node[] nodes, Lift[] lifts, Route[] routes) throws NullElementException {
        this.nodes = nodes;
        this.lifts = lifts;
        this.routes = routes;

        nodeRoutes = new LinkedList[nodes.length];
        nodeLifts = new LinkedList[nodes.length];

        init();
        initAllNodeEdges();
    }
    private void initAllNodeEdges() {
        allNodeEdges = new Edge[nodes.length][];
        for (int i = 0; i < nodes.length; i++) {
            int totalEdges = nodeRoutes[i].getSize() + nodeLifts[i].getSize();
            allNodeEdges[i] = new Edge[totalEdges];

            int index = 0;
            for (var route : nodeRoutes[i]) allNodeEdges[i][index++] = route;
            for (var lift : nodeLifts[i]) allNodeEdges[i][index++] = lift;
        }
    }

    private void init() throws NullElementException {
        for(int i = 0; i < nodes.length; ++i) {
            nodeRoutes[i] = new LinkedList<Route>();
            nodeLifts[i] = new LinkedList<Lift>();
        }

        for (var lift : lifts) {
            nodeLifts[lift.getStartNodeId()].push(lift);
        }

        for (var route : routes) {
            nodeRoutes[route.getStartNodeId()].push(route);
        }
    }

    public Lift getLiftById(int liftId) {
        return lifts[liftId];
    }

    public Edge getEdgeByLocalId(int nodeId, int localEdgeId) { // todo error handling
        return allNodeEdges[nodeId][localEdgeId];
    }

    public Lift[] getLifts() { return lifts; }

    public int getLiftsCount() { return lifts.length; }
    public int getRoutesCount() { return routes.length; }

    public int getNodeEdgesCount(int nodeId) {
        return allNodeEdges[nodeId].length;
    }
    public IList<Route> getNodeRoutes(int nodeId) {
        return nodeRoutes[nodeId];
    }
    public IList<Lift> getNodeLifts(int nodeId) {
        return nodeLifts[nodeId];
    }
}
