package com.mycompany.arbolesbinarios;

import java.util.ArrayList;

public class Punto4_BusquedasArbolA {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 4: BUSQUEDAS EN ARBOL A ===");
        System.out.println("Creando arbol A={10,43,24,-10,54,0,23,82,43}");
        
        ArbolBinario arbolA = new ArbolBinario();
        int[] claves = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        
        for (int i = 0; i < claves.length; i++) {
            arbolA.insertar(claves[i]);
        }
        
        System.out.println("Arbol creado:");
        arbolA.recorridoInOrder();
        System.out.println();
        
        System.out.println("--- Buscando: 22 ---");
        ArrayList<Integer> recorrido1 = arbolA.buscarConRecorrido(22);
        mostrarRecorrido(recorrido1, 22);
        
        System.out.println("--- Buscando: 0 ---");
        ArrayList<Integer> recorrido2 = arbolA.buscarConRecorrido(0);
        mostrarRecorrido(recorrido2, 0);
        
        System.out.println("--- Buscando: 24 ---");
        ArrayList<Integer> recorrido3 = arbolA.buscarConRecorrido(24);
        mostrarRecorrido(recorrido3, 24);
        
        System.out.println("--- Buscando: 23 ---");
        ArrayList<Integer> recorrido4 = arbolA.buscarConRecorrido(23);
        mostrarRecorrido(recorrido4, 23);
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