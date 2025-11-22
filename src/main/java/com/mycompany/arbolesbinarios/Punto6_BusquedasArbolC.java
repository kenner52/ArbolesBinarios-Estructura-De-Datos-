package com.mycompany.arbolesbinarios;

import java.util.ArrayList;

public class Punto6_BusquedasArbolC {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 6: BUSQUEDAS EN ARBOL C ===");
        System.out.println("Creando arbol C={A,Y,E,F,G,X,W,U,Z,R,B}");
        
        ArbolBinarioCaracter arbolC = new ArbolBinarioCaracter();
        char[] claves = {'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B'};
        
        for (int i = 0; i < claves.length; i++) {
            arbolC.insertar(claves[i]);
        }
        
        System.out.println("Arbol creado:");
        arbolC.recorridoInOrder();
        System.out.println();
        
        System.out.println("--- Buscando: U ---");
        ArrayList<Character> recorrido1 = arbolC.buscarConRecorrido('U');
        mostrarRecorrido(recorrido1, 'U');
        
        System.out.println("--- Buscando: V ---");
        ArrayList<Character> recorrido2 = arbolC.buscarConRecorrido('V');
        mostrarRecorrido(recorrido2, 'V');
        
        System.out.println("--- Buscando: W ---");
        ArrayList<Character> recorrido3 = arbolC.buscarConRecorrido('W');
        mostrarRecorrido(recorrido3, 'W');
    }
    
    private static void mostrarRecorrido(ArrayList<Character> recorrido, char valorBuscado) {
        System.out.print("Recorrido: ");
        
        for (int i = 0; i < recorrido.size(); i++) {
            System.out.print(recorrido.get(i));
            if (i < recorrido.size() - 1) {
                System.out.print(" -> ");
            }
        }
        
        boolean encontrado = false;
        if (!recorrido.isEmpty()) {
            char ultimoValor = recorrido.get(recorrido.size() - 1);
            encontrado = (ultimoValor == valorBuscado);
        }
        
        if (!encontrado) {
            System.out.print(" -> NULL");
        }
        
        System.out.println();
        System.out.println("Resultado: " + (encontrado ? "ENCONTRADO" : "NO ENCONTRADO"));
    }
}