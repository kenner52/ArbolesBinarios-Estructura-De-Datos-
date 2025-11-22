package com.mycompany.arbolesbinarios;

public class Punto8_AdicionarArbolB {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 8: ADICIONAR CLAVES AL ARBOL B ===");
        System.out.println("Creando arbol B={32,67,43,25,52,56,78,64,23,67}");
        
        ArbolBinario arbolB = new ArbolBinario();
        int[] claves = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        
        for (int i = 0; i < claves.length; i++) {
            arbolB.insertar(claves[i]);
        }
        
        System.out.println("Arbol B ANTES de adicionar:");
        arbolB.recorridoInOrder();
        arbolB.recorridoPreOrder();
        System.out.println();
        
        int[] nuevasClaves = {24, 26, 27};
        System.out.println("Adicionando claves: {24, 26, 27}");
        
        for (int i = 0; i < nuevasClaves.length; i++) {
            System.out.println("Insertando: " + nuevasClaves[i]);
            arbolB.insertar(nuevasClaves[i]);
        }
        
        System.out.println("Arbol B DESPUES de adicionar:");
        arbolB.recorridoInOrder();
        arbolB.recorridoPreOrder();
        arbolB.recorridoPostOrder();
    }
}