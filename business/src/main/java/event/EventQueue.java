package event;

import event.interfaces.IEvent;
import event.interfaces.IEventQueue;
import exceptions.EmptyCollectionException;
import exceptions.NullElementException;

import interfaces.IList;
import implementations.SortedLinkedList;

public class EventQueue implements IEventQueue {
    private final IList<IEvent> actions;

    public EventQueue() {
        this.actions = new SortedLinkedList<IEvent>();
    }

    @Override
    public void push(IEvent newAction) throws NullElementException {
        actions.push(newAction);
    }

    @Override
    public void push(IEvent[] actions) throws NullElementException {
        for (IEvent action : actions) {
            push(action);
        }
    }

    @Override
    public IEvent pop() throws EmptyCollectionException {
        return actions.popFirst();
    }

    @Override
    public boolean isEmpty() {
        return actions.isEmpty();
    }
}
