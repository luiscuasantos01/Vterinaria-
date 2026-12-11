package paradigmasii.servicio;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import paradigmasii.identidades.Duenos;

@Stateless
public class DuenosService extends AbstractFacade<Duenos> {

    @PersistenceContext(unitName = "veterinariaUnit")
    private EntityManager em;

    public DuenosService() {
        super(Duenos.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public void eliminar(Duenos d) {
        if (d != null) {
            super.eliminar(d.getId());
        }
    }
}