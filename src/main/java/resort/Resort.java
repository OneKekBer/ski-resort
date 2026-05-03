package resort;

import map.Map;

public class Resort {
    private final Map map;
    private final Sportsman[] sportsmen;

    Resort(Map map, Sportsman[] sportsmen) {
        this.map = map;
        this.sportsmen = sportsmen;
    }

    public Sportsman getSportsman(int index) {
        return sportsmen[index];
    }

    public Map getMap() { return map; }
}
