

package ar.com.unpaz.model;

public class SocioVip extends Miembro {

    private double descuento;

    public SocioVip(String nombre, String dni, double costoBase, double descuento) {
        super(nombre, dni, costoBase);
        this.descuento = descuento;
    }

    @Override
    public double calcularCuota() {
        return costoBase - (costoBase * descuento / 100);
    } 
        
    

   
}