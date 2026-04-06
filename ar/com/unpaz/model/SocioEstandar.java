

package ar.com.unpaz.model;

public class SocioEstandar extends Miembro {


    public SocioEstandar(String nombre, String dni, double costoBase) {
        super(nombre, dni, costoBase);
    }

    @Override
    public double calcularCuota() {
        return costoBase;
    }
    
    


}