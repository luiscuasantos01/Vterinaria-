package paradigmasii.backing;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import paradigmasii.identidades.Duenos;
import paradigmasii.identidades.Mascotas;
import paradigmasii.servicio.MascotaService;

@Named(value = "mascotaBacking")
@ViewScoped
public class MascotasBean implements Serializable {

    private Mascotas mascota;
    private List<Mascotas> mascotas;
    private Integer duenoId;

    @Inject
    private transient MascotaService mascotaService;

    @PostConstruct
    public void init() {
        nuevo();
        cargar();
    }

    public void guardar() {
    if (duenoId != null) {
        Duenos d = new Duenos();
        d.setId(duenoId);
        mascota.setDueno(d);
    }
    mascotaService.guardar(mascota);
    nuevo();
    cargar();
}

    public void editar(Mascotas m) {
        this.mascota = m;
    }

    public void eliminar(Mascotas m) {
        mascotaService.eliminar(m);
        cargar();
    }

    public void nuevo() {
        mascota = new Mascotas();
    }

    public void cargar() {
        mascotas = mascotaService.findTodos();
    }
    
    public Integer getDuenoId() { return duenoId; }
    public void setDuenoId(Integer duenoId) { this.duenoId = duenoId; }
    public Mascotas getMascota() { return mascota; }
    public void setMascota(Mascotas mascota) { this.mascota = mascota; }
    public List<Mascotas> getMascotas() { return mascotas; }
    public void setMascotas(List<Mascotas> mascotas) { this.mascotas = mascotas; }
    public MascotaService getMascotaService() { return mascotaService; }
    public void setMascotaService(MascotaService mascotaService) { this.mascotaService = mascotaService; }
}