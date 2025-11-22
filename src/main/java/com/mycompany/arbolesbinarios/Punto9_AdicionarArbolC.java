package com.mycompany.arbolesbinarios;

public class Punto9_AdicionarArbolC {
    public static void main(String[] args) {
        System.out.println("=== PUNTO 9: ADICIONAR CLAVES AL ARBOL C ===");
        System.out.println("Creando arbol C={A,Y,E,F,G,X,W,U,Z,R,B}");
        
        ArbolBinarioCaracter arbolC = new ArbolBinarioCaracter();
        char[] claves = {'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B'};
        
        for (int i = 0; i < claves.length; i++) {
            arbolC.insertar(claves[i]);
        }
        
        System.out.println("Arbol C ANTES de adicionar:");
        arbolC.recorridoInOrder();
        arbolC.recorridoPreOrder();
        System.out.println();
        
        char[] nuevasClaves = {'L', 'M', 'N', 'O'};
        System.out.println("Adicionando claves: {L, M, N, O}");
        
        for (int i = 0; i < nuevasClaves.length; i++) {
            System.out.println("Insertando: " + nuevasClaves[i]);
            arbolC.insertar(nuevasClaves[i]);
        }
        
        System.out.println("Arbol C DESPUES de adicionar:");
        arbolC.recorridoInOrder();
        arbolC.recorridoPreOrder();
        arbolC.recorridoPostOrder();
    }
}