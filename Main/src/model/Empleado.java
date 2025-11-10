package model;

public class Empleado extends Persona {
    private String id;
    private String rol;

    /**
     * Constructor de la clase Empleado
     * @param nombre
     * @param id
     * @param rol
     * @param correo
     * @param telefono
     * @param direccion
     */

    public Empleado(String nombre, String id, String rol, String correo, String telefono, Direccion direccion) {
        super(nombre, correo, telefono, direccion);
        this.id = id;
        this.rol = rol;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Nombre: " + getNombre() + "\nId: " + id + "\nRol: " + rol + "\nCorreo: " + getCorreo() + "\nTelefono: " + getTelefono() + "\nDireccion: " + getDireccion().toString();
    }
}
