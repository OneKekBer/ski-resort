package implementations;

import exceptions.EmptyCollectionException;
import exceptions.NullElementException;
import interfaces.IQueue;

public class CustomQueue<T> implements IQueue<T> {

    private Node<T> head;
    private Node<T> tail;

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Cannot pop from empty queue");
        }

        T value = head.value;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return value;
    }

    @Override
    public void push(T obj) throws NullElementException {
        if (obj == null) {
            throw new NullElementException("Cannot add null element to queue");
        }

        Node<T> newNode = new Node<>(obj);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }
}
