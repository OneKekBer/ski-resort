package implementations;

import exceptions.EmptyCollectionException;
import exceptions.NullElementException;
import interfaces.IList;

import java.util.Iterator;

public class LinkedList<T> implements IList<T> {
    private class Node {
        private Node next;
        private final T value;

        private Node(Node next, T value){
            this.next = next;
            this.value = value;
        }
    }

    private Node tail;
    private Node head;
    private int size;

    public LinkedList(){
        tail = null;
        head = null;
        size = 0;
    }

    @Override
    public void push(T object) throws NullElementException {
        if (object == null) {
            throw new NullElementException("Cannot add null element to list");
        }

        var newNode = new Node(null, object);
        size++;
        if(tail == null){
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public T popFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Cannot pop from empty list");
        }

        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public T getFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Cannot get element from empty list");
        }
        return head.value;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node currentNode = head;

            @Override
            public boolean hasNext() {
                return currentNode != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }

                var resultValue = currentNode.value;
                currentNode = currentNode.next;
                return resultValue;
            }
        };
    }
}
