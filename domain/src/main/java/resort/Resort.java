package resort;

import map.Map;
import sportsman.Sportsman;

public class Resort {
    private final Map map;
    private final Sportsman[] sportsmen;

    public Resort(Map map, Sportsman[] sportsmen) {
        this.map = map;
        this.sportsmen = sportsmen;
    }

    public Sportsman getSportsman(int index) {
        return sportsmen[index];
    }
    public Sportsman[] getSportsmen() { return sportsmen; }

    public Map getMap() { return map; }
}
