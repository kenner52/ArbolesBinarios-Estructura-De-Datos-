package com.mycompany.arbolesbinarios;

import java.util.ArrayList;

public class Punto5_BusquedasArbolB {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 5: BUSQUEDAS EN ARBOL B ===");
        System.out.println("Creando arbol B={32,67,43,25,52,56,78,64,23,67}");
        
        ArbolBinario arbolB = new ArbolBinario();
        int[] claves = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        
        for (int i = 0; i < claves.length; i++) {
            arbolB.insertar(claves[i]);
        }
        
        System.out.println("Arbol creado:");
        arbolB.recorridoInOrder();
        System.out.println();
        
        System.out.println("--- Buscando: 23 ---");
        ArrayList<Integer> recorrido1 = arbolB.buscarConRecorrido(23);
        mostrarRecorrido(recorrido1, 23);
        
        System.out.println("--- Buscando: 24 ---");
        ArrayList<Integer> recorrido2 = arbolB.buscarConRecorrido(24);
        mostrarRecorrido(recorrido2, 24);
        
        System.out.println("--- Buscando: 25 ---");
        ArrayList<Integer> recorrido3 = arbolB.buscarConRecorrido(25);
        mostrarRecorrido(recorrido3, 25);
    }
    
    private static void mostrarRecorrido(ArrayList<Integer> recorrido, int valorBuscado) {
        System.out.print("Recorrido: ");
        
        for (int i = 0; i < recorrido.size(); i++) {
            System.out.print(recorrido.get(i));
            if (i < recorrido.size() - 1) {
                System.out.print(" -> ");
            }
        }
        
        boolean encontrado = false;
        if (!recorrido.isEmpty()) {
            int ultimoValor = recorrido.get(recorrido.size() - 1);
            encontrado = (ultimoValor == valorBuscado);
        }
        
        if (!encontrado) {
            System.out.print(" -> NULL");
        }
        
        System.out.println();
        System.out.println("Resultado: " + (encontrado ? "ENCONTRADO" : "NO ENCONTRADO"));
    }
}