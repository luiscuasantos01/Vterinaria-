
package paradigmasii.rest;

import paradigmasii.identidades.Mascotas;

public class MascotaDTO {
    private Integer id;
    private String nombre;
    private String especie;
    private String raza;
    private String sexo;
    private Double pesoKg;
    private String color;
    private Boolean esterilizado;
    private Integer duenoId;
    private String duenoNombre;

    public static MascotaDTO fromEntity(Mascotas m) {
        MascotaDTO dto = new MascotaDTO();
        dto.setId(m.getId());
        dto.setNombre(m.getNombre());
        dto.setEspecie(m.getEspecie());
        dto.setRaza(m.getRaza());
        dto.setSexo(m.getSexo());
        dto.setPesoKg(m.getPesoKg());
        dto.setColor(m.getColor());
        dto.setEsterilizado(m.getEsterilizado());
        if (m.getDueno() != null) {
            dto.setDuenoId(m.getDueno().getId());
            dto.setDuenoNombre(m.getDueno().getNombre());
        }
        return dto;
    }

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
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Boolean getEsterilizado() { return esterilizado; }
    public void setEsterilizado(Boolean esterilizado) { this.esterilizado = esterilizado; }
    public Integer getDuenoId() { return duenoId; }
    public void setDuenoId(Integer duenoId) { this.duenoId = duenoId; }
    public String getDuenoNombre() { return duenoNombre; }
    public void setDuenoNombre(String duenoNombre) { this.duenoNombre = duenoNombre; }
}