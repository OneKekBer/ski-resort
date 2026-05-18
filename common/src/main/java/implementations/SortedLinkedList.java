package implementations;

import exceptions.EmptyCollectionException;
import exceptions.NullElementException;
import interfaces.IList;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class SortedLinkedList<T extends Comparable<? super T>> implements IList<T> {
    private Node<T> head;
    private int size = 0;

    private class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    @Override
    public void push(T object) throws NullElementException {
        if (object == null) {
            throw new NullElementException("Cannot add null element to list");
        }

        Node<T> newNode = new Node<>(object);

        if (head == null || object.compareTo(head.value) <= 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        Node<T> current = head;
        while (current.next != null && object.compareTo(current.next.value) > 0) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        size++;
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
        return new Iterator<>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }
}
