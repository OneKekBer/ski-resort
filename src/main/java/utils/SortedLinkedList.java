package utils;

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
    public void push(T object) {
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

        // вставка
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    @Override
    public T getById(int id) {
        if (id < 0 || id >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node<T> current = head;
        for (int i = 0; i < id; i++) {
            current = current.next;
        }

        return current.value;
    }

    @Override
    public T popFirst() {
        if (head == null) {
            throw new NoSuchElementException();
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
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }

                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }
}