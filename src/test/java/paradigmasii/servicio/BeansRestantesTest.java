package paradigmasii.servicio;

import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import paradigmasii.backing.LoginBean;
import paradigmasii.backing.MascotasBean;
import paradigmasii.backing.UsuariosBean;
import paradigmasii.identidades.Duenos;
import paradigmasii.identidades.Historial;
import paradigmasii.identidades.Mascotas;
import paradigmasii.identidades.Usuarios;

@ExtendWith(MockitoExtension.class)
public class BeansRestantesTest {

    @Mock
    private MascotaService mascotaService;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private MascotasBean mascotasBean;

    @InjectMocks
    private UsuariosBean usuariosBean;

    @InjectMocks
    private LoginBean loginBean;

    @Test
    void testMascotasBean() {
        Mascotas m = new Mascotas();
        m.setNombre("Firulais");
        when(mascotaService.findTodos()).thenReturn(List.of(m));

        mascotasBean.init();
        assertEquals(1, mascotasBean.getMascotas().size());

        mascotasBean.setDuenoId(3);
        assertEquals(3, mascotasBean.getDuenoId());
        mascotasBean.guardar();
        verify(mascotaService).guardar(any(Mascotas.class));

        mascotasBean.setDuenoId(null);
        mascotasBean.editar(m);
        mascotasBean.guardar();

        mascotasBean.eliminar(m);
        verify(mascotaService).eliminar(m);

        mascotasBean.setMascotas(List.of());
        mascotasBean.setMascotaService(mascotaService);
        assertNotNull(mascotasBean.getMascotaService());
    }

    @Test
    void testUsuariosBean() {
        Usuarios u = new Usuarios();
        u.setNombre("Laura");
        when(usuarioService.findUsuarios()).thenReturn(List.of(u));
        when(usuarioService.findByNombre("Laura")).thenReturn(List.of(u));
        when(usuarioService.findByRol("admin")).thenReturn(List.of(u));

        usuariosBean.init();
        assertEquals(1, usuariosBean.getUsuarios().size());
        assertEquals(3, usuariosBean.getRoles().size());

        usuariosBean.editar(u);
        usuariosBean.guardar();
        verify(usuarioService).guardarUsuario(u);

        usuariosBean.setBusqueda("Laura");
        assertEquals("Laura", usuariosBean.getBusqueda());
        usuariosBean.buscar();

        usuariosBean.setBusqueda("");
        usuariosBean.buscar();

        usuariosBean.setRolFiltro("admin");
        assertEquals("admin", usuariosBean.getRolFiltro());
        usuariosBean.filtrarPorRol();

        usuariosBean.setRolFiltro("");
        usuariosBean.filtrarPorRol();

        usuariosBean.eliminar(u);
        verify(usuarioService).eliminarUsuario(u);

        usuariosBean.setUsuService(usuarioService);
        assertNotNull(usuariosBean.getUsuService());
    }

    @Test
    void testLoginBean() throws IOException {
        Usuarios u = new Usuarios();
        u.setEmail("admin@vet.com");
        loginBean.setMail("admin@vet.com");
        loginBean.setPassword("1234");
        assertEquals("admin@vet.com", loginBean.getMail());
        assertEquals("1234", loginBean.getPassword());

        try (MockedStatic<FacesContext> fcMock = mockStatic(FacesContext.class)) {
            FacesContext fc = mock(FacesContext.class);
            ExternalContext ec = mock(ExternalContext.class);
            fcMock.when(FacesContext::getCurrentInstance).thenReturn(fc);
            when(fc.getExternalContext()).thenReturn(ec);
            when(ec.getRequestContextPath()).thenReturn("/Veterinariasandy-main");

            when(usuarioService.findCredenciales("admin@vet.com", "1234")).thenReturn(u);
            loginBean.login();
            assertNotNull(loginBean.getUsuSes());
            verify(ec).redirect("/Veterinariasandy-main/templates/menu.xhtml");

            when(usuarioService.findCredenciales("admin@vet.com", "1234")).thenReturn(null);
            loginBean.login();
            verify(fc).addMessage(isNull(), any());

            String nav = loginBean.logout();
            verify(ec).invalidateSession();
            assertEquals("/templates/login.xhtml?faces-redirect=true", nav);
        }
    }

    @Test
    void testHistorialEntidad() {
        Historial h = new Historial();
        Duenos d = new Duenos();
        Mascotas m = new Mascotas();
        LocalDate hoy = LocalDate.now();
        LocalDateTime ahora = LocalDateTime.now();

        h.setId(1);
        h.setMascota(m);
        h.setUsuario(d);
        h.setFecha(hoy);
        h.setTipoConsulta("GENERAL");
        h.setDiagnostico("Sano");
        h.setTratamiento("Ninguno");
        h.setMedicamentos("N/A");
        h.setObservaciones("Control anual");
        h.setProximoControl(hoy.plusMonths(6));
        h.prePersist();
        assertNotNull(h.getCreatedAt());

        h.setCreatedAt(ahora);
        assertEquals(1, h.getId());
        assertEquals(m, h.getMascota());
        assertEquals(d, h.getUsuario());
        assertEquals(hoy, h.getFecha());
        assertEquals("GENERAL", h.getTipoConsulta());
        assertEquals("Sano", h.getDiagnostico());
        assertEquals("Ninguno", h.getTratamiento());
        assertEquals("N/A", h.getMedicamentos());
        assertEquals("Control anual", h.getObservaciones());
        assertEquals(hoy.plusMonths(6), h.getProximoControl());
        assertEquals(ahora, h.getCreatedAt());
    }
}