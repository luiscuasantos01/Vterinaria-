

package paradigmasii.servicio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;

public abstract class AbstractFacade<T> {

    private final Class<T> entityClass;

    protected AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected abstract EntityManager getEntityManager();

    public void guardar(T entity) {
        getEntityManager().merge(entity);
    }

    public void eliminar(Object id) {
        if (id == null) {
            return;
        }
        T found = getEntityManager().find(entityClass, id);
        if (found != null) {
            getEntityManager().remove(found);
        }
    }

    public T findById(Object id) {
        if (id == null) {
            return null;
        }
        return getEntityManager().find(entityClass, id);
    }

    public List<T> findTodos() {
        CriteriaQuery<T> cq = getEntityManager().getCriteriaBuilder().createQuery(entityClass);
        cq.select(cq.from(entityClass));
        return getEntityManager().createQuery(cq).getResultList();
    }
}