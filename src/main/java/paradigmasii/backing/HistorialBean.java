package paradigmasii.backing;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import paradigmasii.identidades.Historial;
import paradigmasii.identidades.Mascotas;
import paradigmasii.servicio.HistorialService;

@Named(value = "historialBacking")
@ViewScoped
public class HistorialBean implements Serializable {

    private Historial historial;
    private List<Historial> historiales;

    @Inject
    private transient HistorialService historialService;

    @PostConstruct
    public void init() {
        nuevo();
        cargar();
    }

    public void guardar() {
        historialService.guardar(historial);
        nuevo();
        cargar();
    }

    public void seleccionar(Historial h) {
        this.historial = h;
    }

    public void eliminar(Historial h) {
        historialService.eliminar(h);
        cargar();
    }

    public void nuevo() {
        historial = new Historial();
    }

    public void cargar() {
        historiales = historialService.findTodos();
    }

public Integer getMascotaId() {
    return (historial != null && historial.getMascota() != null) 
        ? historial.getMascota().getId() 
        : null;
}

public void setMascotaId(Integer mascotaId) {
    if (mascotaId != null) {
        Mascotas m = new Mascotas();
        m.setId(mascotaId);
        historial.setMascota(m);
    } else {
        historial.setMascota(null);
    }
}

    public Historial getHistorial() { return historial; }
    public void setHistorial(Historial historial) { this.historial = historial; }
    public List<Historial> getHistoriales() { return historiales; }
    public void setHistoriales(List<Historial> historiales) { this.historiales = historiales; }
}