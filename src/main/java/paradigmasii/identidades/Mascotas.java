package paradigmasii.identidades;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "mascotas")
public class Mascotas implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "especie")
    private String especie;

    @Column(name = "raza")
    private String raza;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "peso_kg")
    private Double pesoKg;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_nacimiento")
    private Date fechaNacimiento;

    @ManyToOne
    @JoinColumn(name = "dueno_id")
    private Duenos dueno;
    
    @Column(name = "color")
private String color;

@Column(name = "esterilizado")
private Boolean esterilizado;

public String getColor() { return color; }
public void setColor(String color) { this.color = color; }
public Boolean getEsterilizado() { return esterilizado; }
public void setEsterilizado(Boolean esterilizado) { this.esterilizado = esterilizado; }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public Double getPesoKg() { return pesoKg; }
    public void setPesoKg(Double pesoKg) { this.pesoKg = pesoKg; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public Duenos getDueno() { return dueno; }
    public void setDueno(Duenos dueno) { this.dueno = dueno; }
}