package event.converter;

import event.LiftEvent;
import map.graph.Lift;

import java.time.LocalTime;

public class LiftToEventConverter {

    public static LiftEvent convert(Lift lift, LocalTime startTime) {
        return new LiftEvent(lift.getId(), startTime);
    }

    public static LiftEvent[] convert(Lift[] source, LocalTime startTime) {
        var events = new LiftEvent[source.length];
        for(int i = 0; i < events.length; ++i){
            events[i] = convert(source[i], startTime);
        }

        return events;
    }
}