package ordenamientodearreglo;

import java.util.InputMismatchException;
import java.util.Scanner;

import Arreglo.Arreglo;
/**
 *
 * @author sfmdo
 */
public class MenuFlujo {
    private Scanner scanner;

    public MenuFlujo() {
        this.scanner = new Scanner(System.in);
    }

    public int obtenerNumero(String mensaje) throws InputMismatchException {
        System.out.print(mensaje);
        return scanner.nextInt();
    }

    public void limpiarBuffer() {
        scanner.nextLine();
    }

    public void cerrar() {
        scanner.close();
    }
}