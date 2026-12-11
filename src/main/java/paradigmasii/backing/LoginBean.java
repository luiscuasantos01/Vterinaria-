package paradigmasii.backing;


import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.ExternalContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import paradigmasii.identidades.Usuarios;
import paradigmasii.servicio.UsuarioService;

@Named(value = "loginBean")
@SessionScoped
public class LoginBean implements Serializable {
    private String mail;
    private String password;
    
    @Inject
    private transient UsuarioService usuService;
    
    private Usuarios usuSes;

    public void login() {
    usuSes = (Usuarios) usuService.findCredenciales(mail, password);
    
    if (usuSes != null) {
        try {
            ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
            // ✅ Con el contexto de la aplicación
            ec.redirect(ec.getRequestContextPath() + "/templates/menu.xhtml");
        } catch (IOException ex) {
            java.util.logging.Logger.getLogger(LoginBean.class.getName()).log(java.util.logging.Level.SEVERE, "Error al redirigir", ex);
        }
    } else {
        addMessage(FacesMessage.SEVERITY_ERROR, "Error de acceso", "Credenciales veterinarias no válidas");
    }
}
    
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/templates/login.xhtml?faces-redirect=true";
    }
    
    public void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }

    // Métodos Getter y Setter Manuales (Reemplazan a Lombok)
    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Usuarios getUsuSes() { return usuSes; }
    public void setUsuSes(Usuarios usuSes) { this.usuSes = usuSes; }
}