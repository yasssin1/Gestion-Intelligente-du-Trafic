package flux;

import pollution.Pollution;

public class RouteData {

    private RouteThread routeThread;
    private Pollution pollutionThread;

    public RouteData(RouteThread routeThread, Pollution pollutionThread) {
        this.routeThread = routeThread;
        this.pollutionThread = pollutionThread;
    }

    public RouteThread getRouteThread() {
        return routeThread;
    }

    public Pollution getPollutionThread() {
        return pollutionThread;
    }
}