
package navessimulacro;

import java.util.Comparator;

public class ComparadorPorCapacidadTripulacion implements Comparator<Nave>{

    @Override
    public int compare(Nave o1, Nave o2) {
        return o2.capacidadTripulacion - o1.capacidadTripulacion;
    }
    
}
