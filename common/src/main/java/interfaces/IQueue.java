package interfaces;

import exceptions.EmptyCollectionException;
import exceptions.NullElementException;

public interface IQueue<T> {
    boolean isEmpty();
    T pop() throws EmptyCollectionException;
    void push(T obj) throws NullElementException;
}
