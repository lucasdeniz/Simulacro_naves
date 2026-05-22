
package navessimulacro;

import java.util.Scanner;

public class Main {
    static Hangar hangar = new Hangar();
    static FabricaNaves fabrica = new FabricaNaves();
    
    
    public static void menu(){
        int opcion;
        Scanner entrada = new Scanner(System.in);
           
        do{
            System.out.println("\n==================================================");
            System.out.println("=== MENU DE GESTION DE EXPEDICIONES ESPACIALES ===");
            System.out.println("==================================================\n");
            System.out.println("1. Agregar Nave");
            System.out.println("2. Mostrar todas las naves");
            System.out.println("3. Iniciar Exploracion");
            System.out.println("4. Mostrar naves ordenadas por nombre");
            System.out.println("5. Mostrar naves ordenadas por año de lanzamiento");
            System.out.println("6. Mostrar naves ordenadas por tripulacion");
            System.out.println("7. Salir");
            System.out.print("Ingrese opcion : ");
            opcion = entrada.nextInt(); entrada.nextLine();
            
            ejecutarOpcion(opcion);
                    
        }
        while(opcion != 7);
    }
    
    public static void ejecutarOpcion(int opcion){
          
        if(opcion == 1){
            Nave nuevaNave = FabricaNaves.CrearNave();

            if(hangar.agregarNave(nuevaNave)){
                System.out.println(" +++ Nave agregada con exito +++");
            }
            else{
                System.out.println("--- Ya existe una Nave con ese nombre y ano de lanzamiento ---");
            }
        }
        else if(opcion == 2){
            System.out.println(hangar.mostrarNaves());
        }
        else if(opcion == 3){
            hangar.iniciarExploracion();
        }
        else if(opcion == 4){
            System.out.println(hangar.ordenaPorNombre());
        }
        else if(opcion == 5){
            System.out.println(hangar.ordenaPorAnio());
        }
        else if(opcion == 6){
            System.out.println(hangar.ordenaPorCapacidadTripulacion());
        }
    }
    
    public static void main(String[] args) {    
        menu();     
    }
    
}
