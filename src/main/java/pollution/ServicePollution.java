package pollution;

import flux.RouteMap;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

@Path("/pollution")
public class ServicePollution {
	
	private RouteMap map = RouteMap.getInstance();
	
    @GET
    @Path("/{route}")
    @Produces(MediaType.APPLICATION_JSON)
    public Pollution getPollution(@PathParam("route") String route) {
        Pollution pollution = map.getPollution(route);

        if(pollution == null) {
            throw new NotFoundException("Route not found");
        }
        return pollution;
    }
    @POST
    @Path("/{route}")
    public boolean setPollution(@PathParam("route") String route) {
        return map.addRoute(route);
    }
    @DELETE
    @Path("/{route}")
    public boolean deletePollution(@PathParam("route") String route) {
        return map.deleteRoute(route);
    }
}