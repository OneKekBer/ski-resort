package actionQueue;

public interface IActionQueue {
    void push(Action action);
    Action pop();
    boolean isEmpty();
}
