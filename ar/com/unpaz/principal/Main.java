

package ar.com.unpaz.principal;


import ar.com.unpaz.model.*;
import java.util.List;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {

        System.out.println("Hola mundo!!!");

        Miembro ss1 = new SocioEstandar("samuel", "37156034", 6000);
        Miembro ss2 = new SocioEstandar("Cintia", "37156265", 10000);

        Miembro sv1 = new SocioVip("Ana", "33678900", 15000, 10);
        Miembro sv2 = new SocioVip("Cata", "45098233", 10000, 15);

        Miembro sc1 = new SocioCorporativo("Micaela","37145908", 5000, "Presidencia");
        Miembro sc2 = new SocioCorporativo("Macarena", "36578134", 5000, "Ministerio de Economia");
    
        List<Miembro> miembro = new ArrayList<Miembro>();
    
        miembro.add(ss1);
        miembro.add(ss2);
        miembro.add(sv1);
        miembro.add(sv2);
        miembro.add(sc1);
        miembro.add(sc2);

        for (Miembro m : miembro) {
            
            m.mostrarDatos();
            System.out.println("Total a pagar: " + m.calcularCuota());
            System.out.println("_________________________________");
        }
    
    }
}