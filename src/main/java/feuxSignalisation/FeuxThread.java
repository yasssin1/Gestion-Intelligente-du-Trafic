package feuxSignalisation;

import flux.RouteThread;

public class FeuxThread implements Runnable {
    private String intersection;
    private RouteThread route1;
    private RouteThread route2;
    private String route1Name;
    private String route2Name;
    private boolean route1Rouge = true;
    private volatile boolean running = true;

    public FeuxThread(String intersection, String route1Name, RouteThread route1,
                                          String route2Name, RouteThread route2) {
        this.intersection = intersection;
        this.route1Name = route1Name;
        this.route1 = route1;
        this.route2Name = route2Name;
        this.route2 = route2;
    }

    public boolean isRougeFor(String routeName) {
        if (routeName.equals(route1Name)) return route1Rouge;
        if (routeName.equals(route2Name)) return !route1Rouge;
        throw new IllegalArgumentException("Route inconnue: " + routeName);
    }

    public String getIntersection() { return intersection; }

    public void stopFeux() { running = false; }

    private void sleep(long time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        int tentative = 0;
        while (running) {
            sleep(60000);

            int flux1 = route1.getNBVehicule();
            int flux2 = route2.getNBVehicule();

            if (route1Rouge) {
                if (flux1 <= flux2 && tentative < 3) {
                    sleep(10000);
                    tentative++;
                    continue;
                }
            } else {
                if (flux1 > flux2 && tentative < 3) {
                    sleep(10000);
                    tentative++;
                    continue;
                }
            }

            route1Rouge = !route1Rouge;
            tentative = 0;
        }
    }
}