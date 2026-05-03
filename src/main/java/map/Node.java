package map;

import utils.Coordinates;

public class Node {
    private final int aboveSeaLevel;
    private final Coordinates position;
    private boolean isConnected; // skomunikowany
    private int id;

    public Node(int aboveSeaLevel, Coordinates position, boolean isConnected, int id) {
        this.aboveSeaLevel = aboveSeaLevel;
        this.position = position;
        this.isConnected = isConnected;
        this.id = id;
    }
}
