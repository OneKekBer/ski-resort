package decision;

import map.graph.EdgeType;

public record Decision(int secondsToEnd, int newCurrentNode, EdgeType edgeType, int edgeId){}
