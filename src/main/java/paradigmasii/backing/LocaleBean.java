package paradigmasii.backing;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Locale;

@Named(value = "localeBean")
@SessionScoped
public class LocaleBean implements Serializable {
    private Locale locale = new Locale("es");
    
    public void cambiarIdioma(String lng) {
        locale = new Locale(lng);
        java.util.logging.Logger.getLogger(LocaleBean.class.getName()).log(java.util.logging.Level.INFO, "Idioma cambiado a: {0}", locale);
        
        FacesContext.getCurrentInstance()
                .getViewRoot()
                .setLocale(locale);
    }

    // Métodos Getter y Setter Manuales (Reemplazan a Lombok)
    public Locale getLocale() { return locale; }
    public void setLocale(Locale locale) { this.locale = locale; }
}