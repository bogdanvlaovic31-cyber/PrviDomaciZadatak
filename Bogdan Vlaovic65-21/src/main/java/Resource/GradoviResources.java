package Resource;

import DrzaveGradovi.Gradovi;
import Services.GradoviServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/Grad")
public class GradoviResources {

    @Inject
    private GradoviServices gradoviServices;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/dodaj")
    public String dodajGrad(Gradovi gradovi){
        gradoviServices.createGrad(gradovi);
        return "Grad Dodat";
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/prikaz")
    public Response getAllGradovi(){
        List<Gradovi> gradovi = gradoviServices.getAllGradovi();
        return Response.ok().entity(gradovi).build();
    }


}
