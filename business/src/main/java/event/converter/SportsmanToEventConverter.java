package event.converter;

import event.SportsmanEvent;
import sportsman.Sportsman;

public class SportsmanToEventConverter {
    public static SportsmanEvent convert(Sportsman source) {
        return new SportsmanEvent(source.getStartTime(), source.getId(), source.getStartNodeId(), null, null);
    }

    public static SportsmanEvent[] convert(Sportsman[] source) {
        var actions = new SportsmanEvent[source.length];
        for(int i = 0; i < actions.length; ++i){
            actions[i] = convert(source[i]);
        }

        return actions;
    }
}
