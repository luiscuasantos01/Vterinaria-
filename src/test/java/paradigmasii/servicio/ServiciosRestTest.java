package paradigmasii.servicio;

import jakarta.ws.rs.ext.RuntimeDelegate;
import org.junit.jupiter.api.BeforeAll;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.ws.rs.core.Response;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import paradigmasii.identidades.Duenos;
import paradigmasii.identidades.Historial;
import paradigmasii.identidades.Mascotas;
import paradigmasii.identidades.Usuarios;
import paradigmasii.rest.DuenoDTO;
import paradigmasii.rest.DuenosRest;
import paradigmasii.rest.MascotaDTO;
import paradigmasii.rest.MascotasRest;

@ExtendWith(MockitoExtension.class)
public class ServiciosRestTest {
    
    @BeforeAll
    static void setupJaxRs() {
        RuntimeDelegate delegate = mock(RuntimeDelegate.class, withSettings().lenient());
        when(delegate.createResponseBuilder()).thenAnswer(inv -> {
            Response.ResponseBuilder rb = mock(Response.ResponseBuilder.class, withSettings().lenient());
            final int[] status = {200};
            final Object[] entity = {null};
            when(rb.status(anyInt())).thenAnswer(i -> { status[0] = i.getArgument(0); return rb; });
            when(rb.status(any(Response.StatusType.class))).thenAnswer(i -> {
                status[0] = ((Response.StatusType) i.getArgument(0)).getStatusCode();
                return rb;
            });
            when(rb.entity(any())).thenAnswer(i -> { entity[0] = i.getArgument(0); return rb; });
            when(rb.build()).thenAnswer(i -> {
                Response r = mock(Response.class, withSettings().lenient());
                when(r.getStatus()).thenReturn(status[0]);
                when(r.getEntity()).thenReturn(entity[0]);
                return r;
            });
            return rb;
        });
        RuntimeDelegate.setInstance(delegate);
    }

    @Mock
    private EntityManager em;

    @InjectMocks
    private DuenosService duenosService;

    @InjectMocks
    private MascotaService mascotaService;

    @InjectMocks
    private HistorialService historialService;

    @Mock
    private DuenosService duenosServiceMock;

    @Mock
    private MascotaService mascotaServiceMock;

    @InjectMocks
    private DuenosRest duenosRest;

    @InjectMocks
    private MascotasRest mascotasRest;

    @Test
    void testDuenosServiceCrud() {
        Duenos d = new Duenos();
        d.setId(1);
        d.setNombre("Juan");
        d.setTelefono("5551234");
        d.setEmail("j@vet.com");
        d.setDireccion("Centro");
        d.setCiudad("Toluca");
        d.setMascotas(List.of());

        duenosService.guardar(d);
        verify(em).merge(d);

        when(em.find(Duenos.class, 1)).thenReturn(d);
        assertEquals("Juan", duenosService.findById(1).getNombre());
        assertNull(duenosService.findById(null));

        duenosService.eliminar(d);
        verify(em).remove(d);
        duenosService.eliminar((Duenos) null);
        duenosService.eliminar((Object) null);

        CriteriaBuilder cb = mock(CriteriaBuilder.class);
        CriteriaQuery<Duenos> cq = mock(CriteriaQuery.class);
        Root<Duenos> root = mock(Root.class);
        TypedQuery<Duenos> tq = mock(TypedQuery.class);
        when(em.getCriteriaBuilder()).thenReturn(cb);
        when(cb.createQuery(Duenos.class)).thenReturn(cq);
        when(cq.from(Duenos.class)).thenReturn(root);
        when(cq.select(root)).thenReturn(cq);
        when(em.createQuery(cq)).thenReturn(tq);
        when(tq.getResultList()).thenReturn(List.of(d));

        assertEquals(1, duenosService.findTodos().size());
    }

    @Test
    void testMascotaServiceCrud() {
        Mascotas nueva = new Mascotas();
        nueva.setNombre("Max");
        nueva.setEspecie("Perro");
        nueva.setRaza("Labrador");
        nueva.setSexo("macho");
        nueva.setPesoKg(10.5);
        nueva.setFechaNacimiento(new Date());
        nueva.setColor("Negro");
        nueva.setEsterilizado(true);

        mascotaService.guardar(nueva);
        verify(em).persist(nueva);

        nueva.setId(2);
        mascotaService.guardar(nueva);
        verify(em).merge(nueva);

        when(em.find(Mascotas.class, 2)).thenReturn(nueva);
        mascotaService.eliminar(nueva);
        verify(em).remove(nueva);
        mascotaService.eliminar((Mascotas) null);

        assertNotNull(nueva.getFechaNacimiento());
        assertTrue(nueva.getEsterilizado());
        assertEquals("Negro", nueva.getColor());
        assertEquals("Labrador", nueva.getRaza());
        assertEquals("macho", nueva.getSexo());
        assertEquals(10.5, nueva.getPesoKg());
    }

    @Test
    void testHistorialServiceCrud() {
        Historial h = new Historial();
        h.setId(1);
        historialService.guardar(h);
        verify(em).merge(h);

        when(em.find(Historial.class, 1)).thenReturn(h);
        historialService.eliminar(h);
        verify(em).remove(h);

        TypedQuery<Historial> tq = mock(TypedQuery.class);
        when(em.createQuery("SELECT h FROM Historial h", Historial.class)).thenReturn(tq);
        when(tq.getResultList()).thenReturn(List.of(h));
        assertEquals(1, historialService.findTodos().size());
    }

    @Test
    void testDuenosRestEndpoints() {
        Duenos d = new Duenos();
        d.setId(1);
        d.setNombre("Ana");
        d.setTelefono("1234567");
        d.setEmail("ana@vet.com");
        d.setDireccion("Av 1");
        d.setCiudad("Metepec");

        when(duenosServiceMock.findTodos()).thenReturn(List.of(d));
        assertEquals(1, duenosRest.listar().size());

        when(duenosServiceMock.findById(1)).thenReturn(d);
        assertEquals(200, duenosRest.obtener(1).getStatus());
        assertEquals(404, duenosRest.obtener(99).getStatus());

        DuenoDTO dto = DuenoDTO.fromEntity(d);
        assertEquals(201, duenosRest.crear(dto).getStatus());
        assertEquals(400, duenosRest.crear(new DuenoDTO()).getStatus());

        assertEquals(200, duenosRest.actualizar(1, dto).getStatus());
        assertEquals(404, duenosRest.actualizar(99, dto).getStatus());

        assertEquals(204, duenosRest.eliminar(1).getStatus());
        assertEquals(404, duenosRest.eliminar(99).getStatus());
    }

    @Test
    void testMascotasRestEndpoints() {
        Duenos d = new Duenos();
        d.setId(1);
        d.setNombre("Ana");

        Mascotas m = new Mascotas();
        m.setId(10);
        m.setNombre("Luna");
        m.setEspecie("Gato");
        m.setDueno(d);

        when(mascotaServiceMock.findTodos()).thenReturn(List.of(m));
        assertEquals(1, mascotasRest.listar().size());

        when(mascotaServiceMock.findById(10)).thenReturn(m);
        assertEquals(200, mascotasRest.obtener(10).getStatus());
        assertEquals(404, mascotasRest.obtener(99).getStatus());

        MascotaDTO dto = MascotaDTO.fromEntity(m);
        when(duenosServiceMock.findById(1)).thenReturn(d);
        Response r = mascotasRest.crear(dto);
        assertEquals(201, r.getStatus());
        assertEquals(400, mascotasRest.crear(new MascotaDTO()).getStatus());

        assertEquals(204, mascotasRest.eliminar(10).getStatus());
        assertEquals(404, mascotasRest.eliminar(99).getStatus());
    }

    @Test
    void testUsuariosEntidad() {
        Usuarios u = new Usuarios();
        u.setId(1L);
        u.setNombre("Admin");
        u.setApellido("Vet");
        u.setEmail("admin@vet.com");
        u.setPassword("1234");
        u.setRol("admin");

        assertEquals(1L, u.getId());
        assertEquals("Admin", u.getNombre());
        assertEquals("Vet", u.getApellido());
        assertEquals("admin@vet.com", u.getEmail());
        assertEquals("1234", u.getPassword());
        assertEquals("admin", u.getRol());
    }
}