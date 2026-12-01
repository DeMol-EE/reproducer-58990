package be.demolee;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/hello")
public class GreetingResource {

    @POST
    public void withoutBody() {
        System.out.println("OK");
    }
}
