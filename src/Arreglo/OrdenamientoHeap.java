/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglo;

/**
 *
 * @author sfmdo
 */
public class OrdenamientoHeap {

  

    private static int obtenerIndiceHijoIzq(int indicePadre) {
        return (2 * indicePadre) + 1;
    }

    private static int obtenerIndiceHijoDer(int indicePadre) {
        return (2 * indicePadre) + 2;
    }
    
    private static boolean tieneHijoIzq(int indicePadre, int limite) {
        int indiceIzq = obtenerIndiceHijoIzq(indicePadre);
        return indiceIzq < limite;
    }

    private static boolean tieneHijoDer(int indicePadre, int limite) {
        int indiceDer = obtenerIndiceHijoDer(indicePadre);
        return indiceDer < limite;
    }
    
    private static void hundir(Arreglo arreglo, int limite, int indicePadre) {
        int mayor = indicePadre; 
        int izq = obtenerIndiceHijoIzq(indicePadre);
        int der = obtenerIndiceHijoDer(indicePadre);

        if (tieneHijoIzq(indicePadre, limite) && arreglo.esMayor(izq, mayor)) {
            mayor = izq;
        }

        if (tieneHijoDer(indicePadre, limite) && arreglo.esMayor(der, mayor)) {
            mayor = der;
        }

        if (mayor != indicePadre) {
            arreglo.swap(indicePadre, mayor);
            hundir(arreglo, limite, mayor); 
        }
    }
    
    private static void construirHeap(Arreglo arreglo, int tamanoArreglo) {
        for (int i = tamanoArreglo / 2 - 1; i >= 0; i--) {
            hundir(arreglo, tamanoArreglo, i);
        }
    }
    
    public static void ordenar(Arreglo arreglo) {
        int n = arreglo.obtenerTamano();

        construirHeap(arreglo, n);
        for (int i = n - 1; i > 0; i--) {
            arreglo.swap(0, i);
            hundir(arreglo, i, 0);
        }
    }
    
}
