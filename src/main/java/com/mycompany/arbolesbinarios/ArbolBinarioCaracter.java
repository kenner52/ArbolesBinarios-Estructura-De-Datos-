package com.mycompany.arbolesbinarios;

import java.util.ArrayList;


public class ArbolBinarioCaracter {
    NodoCaracter raiz;
    
    public ArbolBinarioCaracter() {
        this.raiz = null;
    }
    
   
    public void insertar(char valor) {
        raiz = insertarRecursivo(raiz, valor);
    }
    
    private NodoCaracter insertarRecursivo(NodoCaracter actual, char valor) {
        
        if (actual == null) {
            return new NodoCaracter(valor);
        }
        
    
        if (valor < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } 
       
        else if (valor > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        
        
        return actual;
    }
    

    public ArrayList<Character> buscarConRecorrido(char valor) {
        ArrayList<Character> recorrido = new ArrayList<>();
        buscarRecursivo(raiz, valor, recorrido);
        return recorrido;
    }
    
    private boolean buscarRecursivo(NodoCaracter actual, char valor, ArrayList<Character> recorrido) {
      
        if (actual == null) {
            return false;
        }
        
      
        recorrido.add(actual.dato);
        
        
        if (valor == actual.dato) {
            return true;
        }
        
      
        if (valor < actual.dato) {
            return buscarRecursivo(actual.izquierdo, valor, recorrido);
        } 
       
        else {
            return buscarRecursivo(actual.derecho, valor, recorrido);
        }
    }
    

    public boolean buscar(char valor) {
        return buscarSimple(raiz, valor);
    }
    
    private boolean buscarSimple(NodoCaracter actual, char valor) {
        if (actual == null) {
            return false;
        }
        
        if (valor == actual.dato) {
            return true;
        }
        
        if (valor < actual.dato) {
            return buscarSimple(actual.izquierdo, valor);
        } else {
            return buscarSimple(actual.derecho, valor);
        }
    }
    
  
    public void recorridoInOrder() {
        System.out.print("InOrder: ");
        inOrder(raiz);
        System.out.println();
    }
    
    private void inOrder(NodoCaracter nodo) {
        if (nodo != null) {
            inOrder(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inOrder(nodo.derecho);
        }
    }
    
    
    public void recorridoPreOrder() {
        System.out.print("PreOrder: ");
        preOrder(raiz);
        System.out.println();
    }
    
    private void preOrder(NodoCaracter nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preOrder(nodo.izquierdo);
            preOrder(nodo.derecho);
        }
    }
    
  
    public void recorridoPostOrder() {
        System.out.print("PostOrder: ");
        postOrder(raiz);
        System.out.println();
    }
    
    private void postOrder(NodoCaracter nodo) {
        if (nodo != null) {
            postOrder(nodo.izquierdo);
            postOrder(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }
}