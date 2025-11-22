package com.mycompany.arbolesbinarios;

public class Punto10_EliminarArbolA {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 10: ELIMINAR CLAVES DEL ARBOL A ===");
        System.out.println("Creando arbol A={10,43,24,-10,54,0,23,82,43}");
        
        ArbolBinario arbolA = new ArbolBinario();
        int[] claves = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        
        for (int i = 0; i < claves.length; i++) {
            arbolA.insertar(claves[i]);
        }
        
        System.out.println("Arbol A ANTES de eliminar:");
        arbolA.recorridoInOrder();
        arbolA.recorridoPreOrder();
        System.out.println();
        
        int[] eliminarClaves = {10, 54, 82};
        System.out.println("Eliminando claves: {10, 54, 82}");
        
        for (int i = 0; i < eliminarClaves.length; i++) {
            System.out.println("Eliminando: " + eliminarClaves[i]);
            arbolA.eliminar(eliminarClaves[i]);
        }
        
        System.out.println("Arbol A DESPUES de eliminar:");
        arbolA.recorridoInOrder();
        arbolA.recorridoPreOrder();
        arbolA.recorridoPostOrder();
    }
}