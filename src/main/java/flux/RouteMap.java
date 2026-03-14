package flux;

import java.util.*;
import pollution.Pollution;

public class RouteMap {
	
	private static RouteMap instance = new RouteMap();
	private HashMap<String, RouteData> routes;
	
	public RouteMap() {
		routes = new HashMap<>();
	}

    public static RouteMap getInstance() {
        return instance;
    }
	
	public boolean addRoute(String routeName) {

        if(!routes.containsKey(routeName)) {

            RouteThread route = new RouteThread();
            Thread routeThread = new Thread(route);

            Pollution pollution = new Pollution(routeName);
            Thread pollutionThread = new Thread(pollution);

            routes.put(routeName, new RouteData(route, pollution));

            routeThread.start();
            pollutionThread.start();

            return true;
        }

        System.err.println("route exists already!");
        return false;
    }
	
    public RouteThread getRoute(String routeName) {

        RouteData data = routes.get(routeName);
        if(data == null) return null;

        return data.getRouteThread();
    }
	

    public Pollution getPollution(String routeName) {

        RouteData data = routes.get(routeName);
        if(data == null) return null;

        return data.getPollutionThread();
    }

    
	public Set<String> listRoutes() {
	    return routes.keySet();
	}
	
	public boolean deleteRoute(String routeName) {
		RouteData data = routes.get(routeName);
	    if(data != null) {
            data.getRouteThread().stopRoute();
            data.getPollutionThread().stopSim();

            routes.remove(routeName);

            return true;
	    }
	    System.err.println("route doesn't exist");
	    return false;
    }
}
