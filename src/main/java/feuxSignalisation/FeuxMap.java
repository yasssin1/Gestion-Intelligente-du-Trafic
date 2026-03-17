package feuxSignalisation;

import flux.RouteMap;
import flux.RouteThread;
import java.util.*;

import baseDonnees.DBIntersections;

public class FeuxMap {

    private static FeuxMap instance = new FeuxMap();
    private HashMap<String, FeuxThread> intersections = new HashMap<>();

    public static FeuxMap getInstance() { return instance; }

    private void startIntersection(String intersection, String route1Name, 
                                    String route2Name, RouteMap routeMap) {
        RouteThread r1 = routeMap.getRoute(route1Name);
        RouteThread r2 = routeMap.getRoute(route2Name);
        if (r1 == null || r2 == null) return;

        FeuxThread feux = new FeuxThread(intersection, route1Name, r1, route2Name, r2);
        intersections.put(intersection, feux);
        new Thread(feux).start();
    }

    public boolean addIntersection(String intersection, String route1Name,
                                   String route2Name, RouteMap routeMap) {
        if (intersections.containsKey(intersection)) return false;

        RouteThread r1 = routeMap.getRoute(route1Name);
        RouteThread r2 = routeMap.getRoute(route2Name);
        if (r1 == null || r2 == null) return false;

        startIntersection(intersection, route1Name, route2Name, routeMap);
        DBIntersections.insert(intersection, route1Name, route2Name);
        return true;
    }

    public void loadFromDB(RouteMap routeMap) {
        for (String[] row : DBIntersections.getAll()) {
            String name = row[0], r1 = row[1], r2 = row[2];
            if (!intersections.containsKey(name)) {
                startIntersection(name, r1, r2, routeMap);
            }
        }
    }

    public boolean deleteIntersection(String intersection) {
        FeuxThread feux = intersections.get(intersection);
        if (feux == null) return false;
        feux.stopFeux();
        intersections.remove(intersection);
        DBIntersections.delete(intersection); // ← missing
        return true;
    }

    public boolean isRougeFor(String intersection, String routeName) {
        FeuxThread feux = intersections.get(intersection);
        if (feux == null) throw new RuntimeException("Intersection inconnue");
        return feux.isRougeFor(routeName);
    }

    public Set<String> listIntersections() {
        return intersections.keySet();
    }
}