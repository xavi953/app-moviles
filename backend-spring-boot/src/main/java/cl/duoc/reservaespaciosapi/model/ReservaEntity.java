package cl.duoc.reservaespaciosapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservas")
public class ReservaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String espacio;
    private String fecha;
    private String horario;
    private String motivo;
    private String estado;
    private String correoUsuario;
    private String horaIngreso = "";

    public ReservaEntity() {}

    public ReservaEntity(String espacio, String fecha, String horario, String motivo, String estado, String correoUsuario, String horaIngreso) {
        this.espacio = espacio;
        this.fecha = fecha;
        this.horario = horario;
        this.motivo = motivo;
        this.estado = estado;
        this.correoUsuario = correoUsuario;
        this.horaIngreso = horaIngreso;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getEspacio() { return espacio; }
    public void setEspacio(String espacio) { this.espacio = espacio; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getCorreoUsuario() { return correoUsuario; }
    public void setCorreoUsuario(String correoUsuario) { this.correoUsuario = correoUsuario; }
    public String getHoraIngreso() { return horaIngreso; }
    public void setHoraIngreso(String horaIngreso) { this.horaIngreso = horaIngreso; }
}
