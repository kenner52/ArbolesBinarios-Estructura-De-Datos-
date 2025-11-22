package com.mycompany.arbolesbinarios;

public class Punto2_ArbolB {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 2: CREAR ARBOL B ===");
        System.out.println("Claves: B={32,67,43,25,52,56,78,64,23,67}\n");
        
      
        ArbolBinario arbolB = new ArbolBinario();
        
     
        int[] claves = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        
        
        System.out.println("Insertando claves:");
        for (int i = 0; i < claves.length; i++) {
            System.out.print(claves[i] + " ");
            arbolB.insertar(claves[i]);
        }
        System.out.println("\n");
        
       
        System.out.println("Recorridos del arbol B:");
        arbolB.recorridoInOrder();
        arbolB.recorridoPreOrder();
        arbolB.recorridoPostOrder();
    }
}