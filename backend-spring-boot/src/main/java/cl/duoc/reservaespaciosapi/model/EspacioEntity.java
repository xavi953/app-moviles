package cl.duoc.reservaespaciosapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "espacios")
public class EspacioEntity {
    @Id
    private String nombre;
    private int capacidad;
    private String equipamiento;
    private String ubicacion;
    private String estado = "Disponible";
    private String foto = "";

    public EspacioEntity() {}

    public EspacioEntity(String nombre, int capacidad, String equipamiento, String ubicacion, String estado, String foto) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.equipamiento = equipamiento;
        this.ubicacion = ubicacion;
        this.estado = estado;
        this.foto = foto;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public String getEquipamiento() { return equipamiento; }
    public void setEquipamiento(String equipamiento) { this.equipamiento = equipamiento; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
