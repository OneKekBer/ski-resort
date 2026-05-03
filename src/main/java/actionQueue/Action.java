package actionQueue;

import java.time.LocalTime;

public record Action(int sportsmanId, LocalTime time, int currentNodeId)
        implements Comparable<Action> {
    public Action move(int seconds, int newCurrentNodeId) {
        return new Action(sportsmanId, this.time.plusSeconds(seconds), newCurrentNodeId);
    }

    @Override
    public int compareTo(Action o) {
        return o.time.compareTo(o.time);
    }
}
