package com.mycompany.arbolesbinarios;

public class Punto3_ArbolC {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 3: CREAR ARBOL C ===");
        System.out.println("Claves: C={A,Y,E,F,G,X,W,U,Z,R,B}\n");
        
        ArbolBinarioCaracter arbolC = new ArbolBinarioCaracter();
        
        char[] claves = {'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B'};
        
        System.out.println("Insertando claves:");
        for (int i = 0; i < claves.length; i++) {
            System.out.print(claves[i] + " ");
            arbolC.insertar(claves[i]);
        }
        System.out.println("\n");
        
  
        System.out.println("Recorridos del arbol C:");
        arbolC.recorridoInOrder();
        arbolC.recorridoPreOrder();
        arbolC.recorridoPostOrder();
    }
}