package paradigmasii.servicio;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import paradigmasii.identidades.Historial;

@Stateless
public class HistorialService {

    @PersistenceContext(unitName = "veterinariaUnit")
    private EntityManager em;

    public void guardar(Historial h) {
        em.merge(h);
    }

    public void eliminar(Historial h) {
        Historial found = em.find(Historial.class, h.getId());
        if (found != null)
            em.remove(found);
    }

    public List<Historial> findTodos() {
        return em.createQuery("SELECT h FROM Historial h", Historial.class).getResultList();
    }
}