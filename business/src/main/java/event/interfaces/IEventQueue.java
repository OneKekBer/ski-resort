package event.interfaces;

import exceptions.NullElementException;
import interfaces.IQueue;

public interface IEventQueue extends IQueue<IEvent> {
    void push(IEvent[] actions) throws NullElementException;
}
