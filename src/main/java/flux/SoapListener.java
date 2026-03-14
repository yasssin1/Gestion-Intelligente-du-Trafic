package flux;

import jakarta.servlet.*; 
import jakarta.xml.ws.Endpoint;

public class SoapListener implements ServletContextListener {

    private Endpoint endpoint;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        String url = "http://localhost:6000/ws/FluxVehicules";
        endpoint = Endpoint.publish(url, new ImpFluxVehicules());
        System.out.println("SOAP published on: " + url);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (endpoint != null) endpoint.stop();
    }
}