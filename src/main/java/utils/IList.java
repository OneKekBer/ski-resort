package utils;

public interface IList<T> extends Iterable<T> {
    public void push(T object);
    public T getById(int id);
    public T popFirst();
    public boolean isEmpty();
}
