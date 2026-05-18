package interfaces;

import exceptions.EmptyCollectionException;
import exceptions.NullElementException;

public interface IList<T> extends Iterable<T> {
    void push(T object) throws NullElementException;
    int getSize();
    T popFirst() throws EmptyCollectionException;
    boolean isEmpty();
    T getFirst() throws EmptyCollectionException;
}
