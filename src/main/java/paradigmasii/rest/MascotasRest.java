package paradigmasii.rest;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import paradigmasii.identidades.Duenos;
import paradigmasii.identidades.Mascotas;
import paradigmasii.servicio.DuenosService;
import paradigmasii.servicio.MascotaService;

@Path("/mascotas")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MascotasRest {

    @Inject
    private MascotaService mascotaService;

    @Inject
    private DuenosService duenosService;

    @GET
    public List<MascotaDTO> listar() {
        return mascotaService.findTodos()
                .stream()
                .map(MascotaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response obtener(@PathParam("id") Integer id) {
        Mascotas m = mascotaService.findById(id);
        if (m == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(MascotaDTO.fromEntity(m)).build();
    }

    @POST
    public Response crear(MascotaDTO dto) {
        if (dto == null || dto.getNombre() == null || dto.getNombre().isBlank()
                || dto.getEspecie() == null || dto.getEspecie().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        Mascotas m = new Mascotas();
        m.setNombre(dto.getNombre());
        m.setEspecie(dto.getEspecie());
        m.setRaza(dto.getRaza());
        m.setSexo(dto.getSexo());
        m.setPesoKg(dto.getPesoKg());
        m.setColor(dto.getColor());
        m.setEsterilizado(dto.getEsterilizado());
        if (dto.getDuenoId() != null) {
            Duenos d = duenosService.findById(dto.getDuenoId());
            m.setDueno(d);
        }
        mascotaService.guardar(m);
        return Response.status(Response.Status.CREATED).entity(MascotaDTO.fromEntity(m)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        Mascotas m = mascotaService.findById(id);
        if (m == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        mascotaService.eliminar(m);
        return Response.noContent().build();
    }
}