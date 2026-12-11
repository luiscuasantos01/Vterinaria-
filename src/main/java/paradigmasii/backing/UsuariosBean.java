/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paradigmasii.backing;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import paradigmasii.identidades.Usuarios;
import paradigmasii.servicio.UsuarioService;

@Named(value = "usuarioBacking")
@ViewScoped
public class UsuariosBean implements Serializable {

    private Usuarios usuario;
    private List<Usuarios> usuarios;
    private String busqueda;
    private String rolFiltro;

    @Inject
    private transient UsuarioService usuService;

    @PostConstruct
    public void init() {
        nuevo();
        cargarUsuario();
    }

    public void guardar() {
        usuService.guardarUsuario(usuario);
        nuevo();
        cargarUsuario();
    }

    public void editar(Usuarios u) {
        this.usuario = u;
    }

    public void eliminar(Usuarios u) {
        usuService.eliminarUsuario(u);
        cargarUsuario();
    }

    public void nuevo() {
        usuario = new Usuarios();
    }

    public void cargarUsuario() {
        usuarios = usuService.findUsuarios();
    }

    public void buscar() {
        if (busqueda != null && !busqueda.isEmpty()) {
            usuarios = usuService.findByNombre(busqueda);
        } else {
            cargarUsuario();
        }
    }

    public void filtrarPorRol() {
        if (rolFiltro != null && !rolFiltro.isEmpty()) {
            usuarios = usuService.findByRol(rolFiltro);
        } else {
            cargarUsuario();
        }
    }

    public List<String> getRoles() {
        return Arrays.asList("admin", "veterinario", "recepcionista");
    }

    // Getters y Setters
    public Usuarios getUsuario() { return usuario; }
    public void setUsuario(Usuarios usuario) { this.usuario = usuario; }
    public List<Usuarios> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuarios> usuarios) { this.usuarios = usuarios; }
    public UsuarioService getUsuService() { return usuService; }
    public void setUsuService(UsuarioService usuService) { this.usuService = usuService; }
    public String getBusqueda() { return busqueda; }
    public void setBusqueda(String busqueda) { this.busqueda = busqueda; }
    public String getRolFiltro() { return rolFiltro; }
    public void setRolFiltro(String rolFiltro) { this.rolFiltro = rolFiltro; }
}