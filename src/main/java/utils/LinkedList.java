package utils;

import java.util.Iterator;

public class LinkedList<T> implements IList<T> {
    private class Node {
        private Node next;
        private T value;

        private Node(Node next, T value){
            this.next = next;
            this.value = value;
        }
    }

    private Node tail;
    private Node head;

    public LinkedList(){
        tail = null;
        head = null;
    }

    @Override
    public void push(T object) {
        var newNode = new Node(null, object);
        if(tail == null){
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    @Override
    public T getById(int id) {
        return null;
    }

    @Override
    public T popFirst() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator() {
            private Node currentNode = head;

            @Override
            public boolean hasNext() {
                return currentNode.next != null;
            }

            @Override
            public T next() {
                var resultValue = currentNode.value;
                currentNode = currentNode.next;
                return resultValue;
            }
        };
    }
}
