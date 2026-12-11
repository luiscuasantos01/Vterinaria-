package paradigmasii.servicio;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import paradigmasii.identidades.Mascotas;

@Stateless
public class MascotaService extends AbstractFacade<Mascotas> {

    @PersistenceContext(unitName = "veterinariaUnit")
    private EntityManager em;

    public MascotaService() {
        super(Mascotas.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    @Override
    public void guardar(Mascotas m) {
        if (m.getId() == null) {
            em.persist(m);
        } else {
            em.merge(m);
        }
    }

    public void eliminar(Mascotas m) {
        if (m != null) {
            super.eliminar(m.getId());
        }
    }
}