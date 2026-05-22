
package navessimulacro;

import java.util.ArrayList;
import java.util.Collections;


public class Hangar {
    private ArrayList<Nave> naves;
    
    public Hangar(){
        naves = new ArrayList<>();
    }
    
    public void iniciarExploracion(){
        System.out.println("\n\nINICIANDO PROTOCOLO DE MISIONES ...");
        System.out.println("Las naves de tipo CRUCERO ESTELAR quedan EXCENTAS.\n");
        System.out.println("Las siguentes Naves deben iniciar Mision: ");
        if(!naves.isEmpty()){
            Collections.sort(naves);
            for(Nave n : naves){
                if(n instanceof Carguero || n instanceof Exploracion){
                    System.out.println(n.mostrarNave());
                }
                
            }
        }
    }
    
    public String mostrarNaves(){
        StringBuilder sb = new StringBuilder();
        
        if(!naves.isEmpty()){
            sb.append("\n*** Naves Disponibles ***").append("\n");
            for(Nave n : naves){
                sb.append(n.mostrarNave()).append("\n");
            }
        }
        
        return sb.toString();
    }
    
    public boolean agregarNave(Nave nave){
        for(Nave n : naves){
            if(nave != null){
                if(n.equals(nave)){
                    return false;
                }
            }
        }
        naves.add(nave);
        return true;
    }
    
    public String ordenaPorNombre(){
        StringBuilder sb = new StringBuilder();
        if(!naves.isEmpty()){
            Collections.sort(naves);
            for(Nave n : naves){
                sb.append(n.mostrarNave()).append("\n");
            }    
        }
        
        return sb.toString();
    }
    
    public String ordenaPorAnio(){
        StringBuilder sb = new StringBuilder();
        if(!naves.isEmpty()){
            Collections.sort(naves, new ComparadorPorAnio());
            for(Nave n : naves){
                sb.append(n.mostrarNave()).append("\n");
            }    
        }
        return sb.toString();
    }
    
    public String ordenaPorCapacidadTripulacion(){
        StringBuilder sb = new StringBuilder();
        if(!naves.isEmpty()){
            Collections.sort(naves, new ComparadorPorCapacidadTripulacion());
            for(Nave n : naves){
                sb.append(n.mostrarNave()).append("\n");
            }    
        }
        return sb.toString();
    }
    
}
