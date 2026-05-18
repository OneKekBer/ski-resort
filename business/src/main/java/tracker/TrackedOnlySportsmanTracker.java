package tracker;

import interfaces.io.IOutputProvider;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// SRP violation, in the future implement TrackedOnlySportsmanTracker decorator, which stores SportsmanTracker
public class TrackedOnlySportsmanTracker implements ISportsmanTracker {
    private final IOutputProvider outputProvider;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public TrackedOnlySportsmanTracker(IOutputProvider outputProvider) {
        this.outputProvider = outputProvider;
    }

    @Override
    public void startRoute(LocalTime time, int sportsmanId, int routeId, boolean isTracked) {
        if(!isTracked) return;
        String msg = String.format("%s: Sportowiec %d rozpoczął zjazd trasą %d.",
                time.format(timeFormatter), sportsmanId, routeId);
        outputProvider.print(msg);
    }

    @Override
    public void endRoute(LocalTime time, int sportsmanId, int routeId, boolean isTracked) {
        if(!isTracked) return;
        String msg = String.format("%s: Sportowiec %d zakończył zjazd trasą %d.",
                time.format(timeFormatter), sportsmanId, routeId);
        outputProvider.print(msg);
    }

    @Override
    public void queueForLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked) {
        if(!isTracked) return;
        String msg = String.format("%s: Sportowiec %d stanął w kolejce do wyciągu %d.",
                time.format(timeFormatter), sportsmanId, liftId);
        outputProvider.print(msg);
    }

    @Override
    public void endLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked) {
        if(!isTracked) return;
        String msg = String.format("%s: Sportowiec %d wjechał na górę wyciągiem %d.",
                time.format(timeFormatter), sportsmanId, liftId);
        outputProvider.print(msg);
    }

    @Override
    public void startLift(LocalTime time, int sportsmanId, int liftId, boolean isTracked) {
        if(!isTracked) return;
        String msg = String.format("%s: Sportowiec %d rozpoczął wjazd wyciągiem %d.",
                time.format(timeFormatter), sportsmanId, liftId);
        outputProvider.print(msg);
    }
}
