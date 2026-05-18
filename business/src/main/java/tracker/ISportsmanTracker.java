package tracker;

import java.time.LocalTime;

public interface ISportsmanTracker {
    void startRoute(LocalTime time, int sportsmanId, int routeId, boolean isTracked);
    void endRoute(LocalTime time, int sportsmanId, int routeId, boolean isTracked);
    void queueForLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked);
    void endLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked);
    void startLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked);
}
