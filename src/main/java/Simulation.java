import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

record Action(int sportsmanId, LocalTime time, int currentNodeId) {
    Action move(int seconds, int newCurrentNodeId){
        return new Action(sportsmanId, this.time.plusSeconds(seconds), newCurrentNodeId);
    }
}

// Spotsman`s choice
// Current Node -> check all lifts that starts in current place ->
// check all lift`s peaks trase and find the most attractive
// Also with chance, sportsman can decide use every way in current node with equal chance
class Sportsman {
    private final int skillLevel;
    private final double randomCoefficient;
    private final boolean isTracked;

    Sportsman(int skillLevel, double randomCoefficient, boolean isTracked) {
        this.skillLevel = skillLevel;
        this.randomCoefficient = randomCoefficient;
        this.isTracked = isTracked;
    }


}

class Resort {

}

interface IActionQueue {
    void push(Action action);
    Action pop();
    boolean isEmpty();
}

class ActionQueue implements IActionQueue {
    @Override
    public void push(Action action) {

    }

    @Override
    public Action pop() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

class ResortInputProvider {
    private final int NODES_INPUT_POSITION = 0;
    private final int LIFT_INPUT_POSITION = 1;
    private final int ROUTE_INPUT_POSITION = 2;
    private final int SPORTSMAN_INPUT_POSITION = 3;

    private final String[] data;

    ResortInputProvider(String data) {
        this.data = data.split("\n\n");
    }

    public Sportsman[] getSportsMan(){
        var rawData = data[SPORTSMAN_INPUT_POSITION];
        var data = rawData.split("/n");
        var count = Integer.parseInt(data[0]);

        var arr = new Sportsman[count];
        for(int i = 1; i < data.length; ++i){

        }

        return null;
    }


}

class Route extends Edge {

    protected Route(int startNodeId, int endNodeId) {
        super(startNodeId, endNodeId);
    }
}

//do i need array for just routes and lifts >
class Map {
    private final IList<Node> nodes;
    private final IList<Lift> lifts;
    private final IList<Route> routes;
    private IList<IList<Route>> routesOnNode;
    private IList<IList<Lift>> liftsOnNode;

    Map(IList<Node> nodes, IList<Lift> lifts, IList<Route> routes) {
        this.nodes = nodes;
        this.lifts = lifts;
        this.routes = routes;
    }

    private void init(){

    }


}

record Decision(int time, int newCurrentNode){};

interface IDecisionModule {
    Decision decide(Sportsman sportsman, Map map);
}

class SimpleDecisionModule implements IDecisionModule {
    private final Random randomGenerator;

    SimpleDecisionModule() {
        this.randomGenerator = new Random();
    }

    @Override
    public Decision decide(Sportsman sportsman, Map map) {
        // random

        //calculate
        return null;
    }
}

public class Simulation {
    private final IActionQueue actionQueue;
    private final IDecisionModule decisionModule;

    public Simulation(IActionQueue actionQueue, IDecisionModule decisionModule) {
        this.actionQueue = actionQueue;
        this.decisionModule = decisionModule;
    }

    private void handleOnePerson(){
        //get person
        var action = actionQueue.pop();

        //get current node

        //calculate person chaos
        //get all possible way
        //calculate person choice

        //map has nodes, routes, lifts
        Decision decision = decisionModule.decide(person, map);
        //change time and current node
        action = action.move(decision.time(), decision.newCurrentNode());

        actionQueue.push(action);
    }

    public static void main() {
        var scanner = new Scanner(System.in);
        while (scanner.hasNextLine()){
            var line = scanner.nextLine();
            System.out.println(line);
        }

        var nodeCount = 0;
        var nodes = new Node[nodeCount];

        LinkedList<Route>[] routes = (LinkedList<Route>[])new LinkedList[nodeCount];
        for(var route : routes[1]){
            System.out.println(route.x);
        }

        LinkedList<Lift>[] lifts = (LinkedList<Lift>[])new LinkedList[nodeCount];

    }
}
