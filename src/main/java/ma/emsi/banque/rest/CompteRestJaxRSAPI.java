package ma.emsi.banque.rest;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.Comptes;
import ma.emsi.banque.entity.TypeCompte;
import ma.emsi.banque.repository.CompteRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/banque")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class CompteRestJaxRSAPI {

    private final CompteRepository compteRepository;

    public CompteRestJaxRSAPI(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    /** GET /banque/comptes */
    @Path("/comptes")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Object getComptes(@Context HttpHeaders headers) {
        List<Compte> comptes = compteRepository.findAll();
        return wantsXml(headers) ? new Comptes(comptes) : comptes;
    }

    /** GET /banque/comptes/{id} — un compte par identifiant. */
    @Path("/comptes/{id}")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Object getCompte(@PathParam("id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    /** POST /banque/comptes — creation d'un compte. */
    @Path("/comptes")
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Compte addCompte(Compte compte) {
        compte.setId(null);
        return compteRepository.save(compte);
    }

    /** PUT /banque/comptes/{id} — mise a jour. */
    @Path("/comptes/{id}")
    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Compte updateCompte(@PathParam("id") Long id, Compte compte) {
        Compte existing = compteRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setSolde(compte.getSolde());
        existing.setDateCreation(compte.getDateCreation());
        existing.setType(compte.getType());
        return compteRepository.save(existing);
    }

    /** DELETE /banque/comptes/{id} — suppression. */
    @Path("/comptes/{id}")
    @DELETE
    public Response deleteCompte(@PathParam("id") Long id) {
        if (!compteRepository.existsById(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        compteRepository.deleteById(id);
        return Response.noContent().build();
    }

    /** GET /banque/comptes/type/{type} — filtrage par type de compte. */
    @Path("/comptes/type/{type}")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Object getComptesByType(@PathParam("type") TypeCompte type, @Context HttpHeaders headers) {
        List<Compte> comptes = compteRepository.findByType(type);
        return wantsXml(headers) ? new Comptes(comptes) : comptes;
    }

    private static boolean wantsXml(HttpHeaders headers) {
        for (MediaType mt : headers.getAcceptableMediaTypes()) {
            if (mt.isCompatible(MediaType.APPLICATION_XML_TYPE)) {
                return true;
            }
            if (mt.isCompatible(MediaType.APPLICATION_JSON_TYPE)) {
                return false;
            }
        }
        return false;
    }
}
