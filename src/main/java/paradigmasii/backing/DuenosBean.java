package paradigmasii.backing;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import paradigmasii.identidades.Duenos;
import paradigmasii.servicio.DuenosService;

@Named(value = "duenoBacking")
@ViewScoped
public class DuenosBean implements Serializable {

    private Duenos dueno;
    private List<Duenos> duenos;

    @Inject
    private transient DuenosService duenoService;

    @PostConstruct
    public void init() {
        nuevo();
        cargar();
    }

    public void guardar() {
        duenoService.guardar(dueno);
        nuevo();
        cargar();
    }

    public void editar(Duenos d) {
        this.dueno = d;
    }

    public void eliminar(Duenos d) {
        duenoService.eliminar(d);
        cargar();
    }

    public void nuevo() {
        dueno = new Duenos();
    }

    public void cargar() {
        duenos = duenoService.findTodos();
    }

    public Duenos getDueno() { return dueno; }
    public void setDueno(Duenos dueno) { this.dueno = dueno; }
    public List<Duenos> getDuenos() { return duenos; }
    public void setDuenos(List<Duenos> duenos) { this.duenos = duenos; }
    public DuenosService getDuenoService() { return duenoService; }
    public void setDuenoService(DuenosService duenoService) { this.duenoService = duenoService; }
}