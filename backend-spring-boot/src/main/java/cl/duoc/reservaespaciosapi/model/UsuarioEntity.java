package cl.duoc.reservaespaciosapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class UsuarioEntity {
    @Id
    private String correo;
    private String nombre;
    private String apellido;
    private String rol;
    private String password;
    @Column(columnDefinition = "TEXT")
    private String foto = "";

    public UsuarioEntity() {}

    public UsuarioEntity(String correo, String nombre, String apellido, String rol, String password, String foto) {
        this.correo = correo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
        this.password = password;
        this.foto = foto;
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
