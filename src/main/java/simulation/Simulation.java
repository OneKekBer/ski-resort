package simulation;

import actionQueue.IActionQueue;
import decisionModule.Decision;
import decisionModule.IDecisionModule;
import resort.Resort;

import java.util.Scanner;

public class Simulation {
    private final IActionQueue actionQueue;
    private final IDecisionModule decisionModule;
    private final Resort resort;

    public Simulation(IActionQueue actionQueue, IDecisionModule decisionModule, Resort resort) {
        this.actionQueue = actionQueue;
        this.decisionModule = decisionModule;
        this.resort = resort;
    }

    private void handleOnePerson(){
        //get person
        var action = actionQueue.pop();
        // TODO: maybe on null check??
        var sportsman = resort.getSportsman(action.sportsmanId());
        //get current node

        //calculate person chaos
        //get all possible way
        //calculate person choice

        //map has nodes, routes, lifts
        Decision decision = decisionModule.makeDecision(sportsman, resort.getMap(), action.currentNodeId());
        //change time and current node
        action = action.move(decision.time(), decision.newCurrentNode());

        actionQueue.push(action);
    }

    public void run() {

    }
}
