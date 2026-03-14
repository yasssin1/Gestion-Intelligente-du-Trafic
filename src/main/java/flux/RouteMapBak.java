//package flux;
//
//import java.util.*;
//
//public class RouteMapBak {
//	
//	private HashMap<String, RouteThread> routes;
//	
//	public RouteMapBak() {
//		routes = new HashMap<>();
//	}
//
//	
//	public boolean addRoute(String routeName) {
//		if(!routes.containsKey(routeName)) {
//
//            RouteThread route = new RouteThread();
//            Thread thread = new Thread(route);
//
//            routes.put(routeName, route);
//
//            thread.start();
//            
//            return true;
//        }
//		System.err.println("route exists already!");
//		return false;
//	}
//	
//	public RouteThread getRoute(String routeName) {
//		return routes.get(routeName);
//	}
//	
//	public Set<String> listRoutes() {
//	    return routes.keySet();
//	}
//	
//	public boolean deleteRoute(String routeName) {
//		RouteThread route = routes.get(routeName);
//	    if(route != null) {
//	        route.stopRoute();
//	        routes.remove(routeName);
//	        return true;
//	    }
//	    System.err.println("route doesn't exist");
//	    return false;
//    }
//}
