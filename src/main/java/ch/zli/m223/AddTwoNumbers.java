package ch.zli.m223;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;

@Path("/calculator")
public class AddTwoNumbers {
    @GET
    @Path("/add/{a}/{b}")
    @Produces(MediaType.TEXT_PLAIN)
    public String addNumbers(@PathParam("a") int a, @PathParam("b") int b) {
        int result = a + b;
        return String.valueOf(result);
    }
}
