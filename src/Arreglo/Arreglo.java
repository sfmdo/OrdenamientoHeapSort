/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglo;

/**
 *
 * @author sfmdo
 */
public class Arreglo {
    private int[] arr;
    private int tamanoArr;
    
   public Arreglo(int tamano) throws IllegalArgumentException{
       if (tamano <= 0) {
        throw new IllegalArgumentException("El tamaño del arreglo debe ser mayor a 0.");
       }
       this.arr = new int[tamano];
       this.tamanoArr = tamano;
   }
   
   public int obtenerTamano(){
       return this.tamanoArr;
   }
   public void modificarIndice(int indice, int valor){
       arr[indice] = valor;
   }
   
   public int valorIndice(int indice){
       return arr[indice];
   }
   
   public void swap(int indice1, int indice2){
       int valorTemporal = arr[indice2];
       arr[indice2] = arr[indice1];
       arr[indice1] = valorTemporal;
   }
   
   public void imprimirArreglo(){
       for(int i = 0; i<tamanoArr ; i++){
           System.out.print(arr[i]);
           System.out.print(" , ");
       }
       System.out.println("");
   }
   
   public void llenarAleatoriamente(){
       int valorAleatorio;
       for(int i = 0; i<tamanoArr ; i++){
           valorAleatorio = (int)Math.floor(Math.random()*1000+1);
           arr[i] = valorAleatorio;
       }
   }
   
   public boolean esMayor(int indice1, int indice2) {
       return arr[indice1] > arr[indice2];
   }
   
   public void ordenarPorHeap(){
       OrdenamientoHeap.ordenar(this);
   }
}
