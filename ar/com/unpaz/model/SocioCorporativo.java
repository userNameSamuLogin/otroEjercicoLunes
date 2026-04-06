

package ar.com.unpaz.model;

public class SocioCorporativo extends Miembro {

    private String nombreEmpresa;

    public SocioCorporativo(String nombre, String dni, double costoBase, String empresa) {
        super(nombre, dni, costoBase);
        this.nombreEmpresa = empresa;
    }

    @Override
    public double calcularCuota() {
        return costoBase  * 0.75;

    }


}