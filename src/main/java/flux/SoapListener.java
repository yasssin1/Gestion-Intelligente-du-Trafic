package flux;

import feuxSignalisation.FeuxMap;
import feuxSignalisation.ImpFeuxSignalisation;
import jakarta.servlet.*; 
import jakarta.xml.ws.Endpoint;

public class SoapListener implements ServletContextListener {

	private Endpoint endpoint1;
	private Endpoint endpoint2;

	@Override
	public void contextInitialized(ServletContextEvent sce) {
	    RouteMap.getInstance().loadFromDB();
	    FeuxMap.getInstance().loadFromDB(RouteMap.getInstance());
	    
	    endpoint1 = Endpoint.publish("http://localhost:6000/ws/FluxVehicules", new ImpFluxVehicules());
	    endpoint2 = Endpoint.publish("http://localhost:6001/ws/FeuxSignalisation", new ImpFeuxSignalisation());
	}

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (endpoint1 != null) endpoint1.stop();
        if (endpoint2 != null) endpoint2.stop();
    }
}