package Resource;

import DrzaveGradovi.Drzava;
import Services.DrzavaServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/drzava")
public class DrzavaResources {

        @Inject
        private DrzavaServices drzavaService;

        @POST
        @Consumes(MediaType.APPLICATION_JSON)
        @Path("/dodaj")
        public String dodajDrzavu(Drzava drzava){
            drzavaService.createDrzava(drzava);
            return "Drzava dodata";
        }

        @GET
        @Produces(MediaType.APPLICATION_JSON)
        @Path("/prikaz")
        public Response getAllDrzave(){
            List<Drzava> drzave = drzavaService.getAllDrzave();
            return Response.ok().entity(drzave).build();
        }
    }


