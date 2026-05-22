package navessimulacro;

import java.util.Comparator;

public class ComparadorPorAnio implements Comparator<Nave>{

    @Override
    public int compare(Nave o1, Nave o2) {
        return o2.anioLanzamiento - o1.anioLanzamiento;
    }
    
}
