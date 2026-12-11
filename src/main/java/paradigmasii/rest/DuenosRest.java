
package paradigmasii.rest;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import paradigmasii.identidades.Duenos;
import paradigmasii.servicio.DuenosService;

@Path("/duenos")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DuenosRest {

    @Inject
    private DuenosService duenosService;

    @GET
    public List<DuenoDTO> listar() {
        return duenosService.findTodos()
                .stream()
                .map(DuenoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response obtener(@PathParam("id") Integer id) {
        Duenos d = duenosService.findById(id);
        if (d == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(DuenoDTO.fromEntity(d)).build();
    }

    @POST
    public Response crear(DuenoDTO dto) {
        if (dto == null || dto.getNombre() == null || dto.getNombre().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        Duenos d = new Duenos();
        d.setNombre(dto.getNombre());
        d.setTelefono(dto.getTelefono());
        d.setEmail(dto.getEmail());
        d.setDireccion(dto.getDireccion());
        d.setCiudad(dto.getCiudad());
        duenosService.guardar(d);
        return Response.status(Response.Status.CREATED).entity(dto).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Integer id, DuenoDTO dto) {
        Duenos d = duenosService.findById(id);
        if (d == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        if (dto.getNombre() != null) d.setNombre(dto.getNombre());
        d.setTelefono(dto.getTelefono());
        d.setEmail(dto.getEmail());
        d.setDireccion(dto.getDireccion());
        d.setCiudad(dto.getCiudad());
        duenosService.guardar(d);
        return Response.ok(DuenoDTO.fromEntity(d)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        Duenos d = duenosService.findById(id);
        if (d == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        duenosService.eliminar(d);
        return Response.noContent().build();
    }
}