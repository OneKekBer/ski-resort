package factories;

import exceptions.DataStructureException;
import interfaces.io.IInputProvider;
import map.Map;
import resort.Resort;

public class ResortFactory {
    private final IInputProvider inputProvider;

    public ResortFactory(IInputProvider inputProvider) {
        this.inputProvider = inputProvider;
    }

    public Resort create() throws DataStructureException {
        var sportsmen = inputProvider.getSportsmen();
        var map = new Map(inputProvider.getNodes(), inputProvider.getLifts(), inputProvider.getRoutes());
        return new Resort(map, sportsmen);
    }
}
