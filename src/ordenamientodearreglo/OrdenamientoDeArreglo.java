package ordenamientodearreglo;

import Arreglo.Arreglo;
import java.util.InputMismatchException;
/**
 *
 * @author sfmdo
 */
public class OrdenamientoDeArreglo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MenuFlujo menu = new MenuFlujo();
        boolean flujoCompletado = false;

        while (!flujoCompletado) {
            try {
                int tamano = menu.obtenerNumero("Ingresa el tamaño del arreglo que deseas crear: ");

                Arreglo miArreglo = new Arreglo(tamano);

                miArreglo.llenarAleatoriamente();

                System.out.println("\n Arreglo original ");
                miArreglo.imprimirArreglo();

                miArreglo.ordenarPorHeap();

                System.out.println("\n Arreglo ordenado ");
                miArreglo.imprimirArreglo();

                flujoCompletado = true;

            } catch (InputMismatchException e) {
                System.out.println("Error: Debes ingresar un número entero válido.\n");
                menu.limpiarBuffer();
                
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            }
        }

        menu.cerrar();
       
    }
    
}
