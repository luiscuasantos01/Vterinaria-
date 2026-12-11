package paradigmasii.servicio;

import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;
import java.util.List;
import java.util.Locale;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import paradigmasii.backing.DuenosBean;
import paradigmasii.backing.HistorialBean;
import paradigmasii.backing.LocaleBean;
import paradigmasii.identidades.Duenos;
import paradigmasii.identidades.Historial;
import paradigmasii.identidades.Mascotas;

@ExtendWith(MockitoExtension.class)
public class BeansBasicosTest {

    @Mock
    private DuenosService duenosService;

    @Mock
    private HistorialService historialService;

    @InjectMocks
    private DuenosBean duenosBean;

    @InjectMocks
    private HistorialBean historialBean;

    @Test
    void testDuenosBean() {
        Duenos d = new Duenos();
        d.setNombre("Carlos");
        when(duenosService.findTodos()).thenReturn(List.of(d));

        duenosBean.init();
        assertNotNull(duenosBean.getDueno());
        assertEquals(1, duenosBean.getDuenos().size());

        duenosBean.editar(d);
        assertEquals("Carlos", duenosBean.getDueno().getNombre());

        duenosBean.guardar();
        verify(duenosService).guardar(d);

        duenosBean.eliminar(d);
        verify(duenosService).eliminar(d);
    }

    @Test
    void testHistorialBean() {
        Historial h = new Historial();
        Mascotas m = new Mascotas();
        m.setId(5);
        h.setMascota(m);
        when(historialService.findTodos()).thenReturn(List.of(h));

        historialBean.init();
        assertNull(historialBean.getMascotaId());

        historialBean.setMascotaId(5);
        assertEquals(5, historialBean.getMascotaId());

        historialBean.setMascotaId(null);
        assertNull(historialBean.getMascotaId());

        historialBean.seleccionar(h);
        historialBean.guardar();
        verify(historialService).guardar(h);

        historialBean.eliminar(h);
        verify(historialService).eliminar(h);
    }

    @Test
    void testLocaleBean() {
        LocaleBean bean = new LocaleBean();
        assertEquals("es", bean.getLocale().getLanguage());

        try (MockedStatic<FacesContext> fcMock = mockStatic(FacesContext.class)) {
            FacesContext fc = mock(FacesContext.class);
            UIViewRoot root = mock(UIViewRoot.class);
            fcMock.when(FacesContext::getCurrentInstance).thenReturn(fc);
            when(fc.getViewRoot()).thenReturn(root);

            bean.cambiarIdioma("en");
            assertEquals("en", bean.getLocale().getLanguage());
            verify(root).setLocale(Locale.forLanguageTag("en"));
        }
    }
}