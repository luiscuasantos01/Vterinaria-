package paradimasii.servicio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import paradigmasii.identidades.Usuarios;
import paradigmasii.servicio.UsuarioService;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private EntityManager em;

    @InjectMocks
    private UsuarioService service;

    @Test
    void testGuardarUsuario() {
        Usuarios usuarios = new Usuarios();
        service.guardarUsuario(usuarios);
        verify(em).merge(usuarios);
    }

    @Test
    void eliminarDebeRemoverUsuarioCuandoExiste() {
        Usuarios usuarios = new Usuarios();
        usuarios.setId(1L);
        when(em.find(Usuarios.class, 1L)).thenReturn(usuarios);
        service.eliminarUsuario(usuarios);
        verify(em).remove(usuarios);
    }

    @Test
    void eliminarNoDebeRemoverCuandoNoExiste() {
        Usuarios usuarios = new Usuarios();
        usuarios.setId(1L);
        when(em.find(Usuarios.class, 1L)).thenReturn(null);
        service.eliminarUsuario(usuarios);
        verify(em, never()).remove(any());
    }

    @Test
    void loginDebeRetornarUsuario() {
        TypedQuery<Usuarios> query = mock(TypedQuery.class);
        Usuarios usuarios = new Usuarios();
        when(em.createQuery(anyString(), eq(Usuarios.class))).thenReturn(query);
        when(query.setParameter(eq("email"), any())).thenReturn(query);
        when(query.setParameter(eq("pwd"), any())).thenReturn(query);
        when(query.getSingleResult()).thenReturn(usuarios);

        Usuarios resultado = service.findCredenciales("test@test.com", "123");
        assertNotNull(resultado);
    }

    @Test
    void loginNoDebeRetornarUsuario() {
        TypedQuery<Usuarios> query = mock(TypedQuery.class);
        when(em.createQuery(anyString(), eq(Usuarios.class))).thenReturn(query);
        when(query.setParameter(eq("email"), any())).thenReturn(query);
        when(query.setParameter(eq("pwd"), any())).thenReturn(query);
        when(query.getSingleResult()).thenThrow(new NoResultException());

        Usuarios resultado = service.findCredenciales("test@test.com", "123");
        assertNull(resultado);
    }

    @Test
    void listarDebeRetornarUsuarios() {
        TypedQuery<Usuarios> query = mock(TypedQuery.class);
        List<Usuarios> usuarios = Arrays.asList(new Usuarios(), new Usuarios());
        when(em.createQuery("SELECT u FROM Usuarios u ORDER BY u.nombre", Usuarios.class)).thenReturn(query);
        when(query.getResultList()).thenReturn(usuarios);

        List<Usuarios> resultado = service.findUsuarios();
        assertEquals(2, resultado.size());
        verify(query).getResultList();
    }

    @Test
    void findByNombreDebeRetornarCoincidencias() {
        TypedQuery<Usuarios> query = mock(TypedQuery.class);
        when(em.createQuery(anyString(), eq(Usuarios.class))).thenReturn(query);
        when(query.setParameter(eq("nombre"), eq("%Ana%"))).thenReturn(query);
        when(query.getResultList()).thenReturn(Arrays.asList(new Usuarios()));

        List<Usuarios> resultado = service.findByNombre("Ana");
        assertEquals(1, resultado.size());
    }

    @Test
    void findByRolDebeRetornarPorRol() {
        TypedQuery<Usuarios> query = mock(TypedQuery.class);
        when(em.createQuery(anyString(), eq(Usuarios.class))).thenReturn(query);
        when(query.setParameter(eq("rol"), eq("admin"))).thenReturn(query);
        when(query.getResultList()).thenReturn(Arrays.asList(new Usuarios()));

        List<Usuarios> resultado = service.findByRol("admin");
        assertEquals(1, resultado.size());
    }

    @Test
    void findByIdDebeRetornarUsuario() {
        Usuarios u = new Usuarios();
        u.setId(5L);
        when(em.find(Usuarios.class, 5L)).thenReturn(u);

        Usuarios resultado = service.findById(5L);
        assertNotNull(resultado);
        assertEquals(5L, resultado.getId());
    }
}