package resort;

import map.Map;

import java.util.Arrays;

public class ResortFactory {
    private final IInputProvider inputProvider;

    public ResortFactory(IInputProvider inputProvider) {
        this.inputProvider = inputProvider;
    }

    public Resort create(){
        var sportsmen = inputProvider.getSportsmen();
        Arrays.sort(sportsmen);
        var map = new Map(inputProvider.getNodes(), inputProvider.getLifts(), inputProvider.getRoutes());

        return new Resort(map, sportsmen);
    }
}
