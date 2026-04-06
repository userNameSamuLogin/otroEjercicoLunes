


package ar.com.unpaz.model;


public abstract class Miembro {

    protected String nombre;
    protected String dni;
    protected double costoBase;

    public Miembro(String nombre, String dni, double costoBase) {
        this.nombre = nombre;
        this.dni = dni;
        this.costoBase = costoBase;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }

    public double getCostoBase() {
        return costoBase;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public abstract double calcularCuota();

    public void mostrarDatos() {
        System.out.println("CLIENTE NOMBRE: " + getNombre() + "-DNI: "+ getDni());
    }

}