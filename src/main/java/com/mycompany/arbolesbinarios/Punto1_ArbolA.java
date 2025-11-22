package com.mycompany.arbolesbinarios;

public class Punto1_ArbolA {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 1: CREAR ARBOL A ===");
        System.out.println("Claves: A={10,43,24,-10,54,0,23,82,43}\n");
        
      
        ArbolBinario arbolA = new ArbolBinario();
        
        
        int[] claves = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        
    
        System.out.println("Insertando claves:");
        for (int i = 0; i < claves.length; i++) {
            System.out.print(claves[i] + " ");
            arbolA.insertar(claves[i]);
        }
        System.out.println("\n");
        
       
        System.out.println("Recorridos del arbol A:");
        arbolA.recorridoInOrder();
        arbolA.recorridoPreOrder();
        arbolA.recorridoPostOrder();
    }
}