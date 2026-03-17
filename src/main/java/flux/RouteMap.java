package flux;

import java.util.*;

import baseDonnees.DBRoutes;
import baseDonnees.DBTrafficData;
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
	

    private void startRoute(String routeName) {
        RouteThread route = new RouteThread();
        Pollution pollution = new Pollution(routeName);
        routes.put(routeName, new RouteData(route, pollution));
        new Thread(route).start();
        new Thread(pollution).start();

        new Thread(() -> {
            while (routes.containsKey(routeName)) {
                DBTrafficData.insert(routeName, route.getNBVehicule(), pollution.getNiveau());
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    
    public boolean addRoute(String routeName) {
        if (!routes.containsKey(routeName)) {
            startRoute(routeName);
            DBRoutes.insert(routeName);
            return true;
        }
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

            DBRoutes.delete(routeName);
            return true;
	    }
	    System.err.println("route doesn't exist");
	    return false;
    }
	
	
	//a lancement pour lire la base donnee
	public void loadFromDB() {
	    for (String name : DBRoutes.getAll()) {
	        if (!routes.containsKey(name)) {
	            startRoute(name); // ← no DB write
	        }
	    }
	}
}
