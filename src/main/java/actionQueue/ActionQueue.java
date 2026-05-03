package actionQueue;

import decisionModule.Decision;
import utils.IList;
import utils.LinkedList;
import utils.SortedLinkedList;

public class ActionQueue implements IActionQueue {
    private final IList<Action> actions = new SortedLinkedList<Action>();

    public ActionQueue() { }

    @Override
    public void push(Action newAction) {
        actions.push(newAction);
    }

    @Override
    public Action pop() {
        return actions.popFirst();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}
