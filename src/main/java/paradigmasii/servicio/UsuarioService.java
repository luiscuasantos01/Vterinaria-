/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paradigmasii.servicio;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;
import paradigmasii.identidades.Usuarios;

@Stateless
public class UsuarioService {

    @PersistenceContext(unitName = "veterinariaUnit")
    private EntityManager em;

    public void guardarUsuario(Usuarios usu) {
        em.merge(usu);
    }

    public void eliminarUsuario(Usuarios usu) {
        Usuarios u = em.find(Usuarios.class, usu.getId());
        if (u != null)
            em.remove(u);
    }

    public Usuarios findCredenciales(String mail, String password) {
        try {
            Query qry = em.createQuery(
                "SELECT u FROM Usuarios u WHERE u.email=:email AND u.password=:pwd",
                Usuarios.class);
            qry.setParameter("email", mail);
            qry.setParameter("pwd", password);
            return (Usuarios) qry.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public List<Usuarios> findUsuarios() {
        return em.createQuery(
            "SELECT u FROM Usuarios u ORDER BY u.nombre", Usuarios.class).getResultList();
    }

    public List<Usuarios> findByNombre(String nombre) {
        return em.createQuery(
            "SELECT u FROM Usuarios u WHERE u.nombre LIKE :nombre OR u.apellido LIKE :nombre",
            Usuarios.class)
            .setParameter("nombre", "%" + nombre + "%")
            .getResultList();
    }

    public List<Usuarios> findByRol(String rol) {
        return em.createQuery(
            "SELECT u FROM Usuarios u WHERE u.rol=:rol ORDER BY u.nombre",
            Usuarios.class)
            .setParameter("rol", rol)
            .getResultList();
    }

    public Usuarios findById(Long id) {
        return em.find(Usuarios.class, id);
    }
}