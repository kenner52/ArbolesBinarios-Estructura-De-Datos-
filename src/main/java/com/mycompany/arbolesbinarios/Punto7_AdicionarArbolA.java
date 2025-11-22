package com.mycompany.arbolesbinarios;

public class Punto7_AdicionarArbolA {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 7: ADICIONAR CLAVES AL ARBOL A ===");
        System.out.println("Creando arbol A={10,43,24,-10,54,0,23,82,43}");
        
        ArbolBinario arbolA = new ArbolBinario();
        int[] claves = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        
        for (int i = 0; i < claves.length; i++) {
            arbolA.insertar(claves[i]);
        }
        
        System.out.println("Arbol A ANTES de adicionar:");
        arbolA.recorridoInOrder();
        arbolA.recorridoPreOrder();
        System.out.println();
        
        int[] nuevasClaves = {-5, -3, 22, 44};
        System.out.println("Adicionando claves: {-5, -3, 22, 44}");
        
        for (int i = 0; i < nuevasClaves.length; i++) {
            System.out.println("Insertando: " + nuevasClaves[i]);
            arbolA.insertar(nuevasClaves[i]);
        }
        
        System.out.println("Arbol A DESPUES de adicionar:");
        arbolA.recorridoInOrder();
        arbolA.recorridoPreOrder();
        arbolA.recorridoPostOrder();
    }
}