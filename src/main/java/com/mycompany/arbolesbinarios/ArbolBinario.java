package com.mycompany.arbolesbinarios;

import java.util.ArrayList;

public class ArbolBinario {
    NodoArbol raiz;
    
    public ArbolBinario() {
        this.raiz = null;
    }
    
    
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }
    
    private NodoArbol insertarRecursivo(NodoArbol actual, int valor) {
        
        if (actual == null) {
            return new NodoArbol(valor);
        }
        
        
        if (valor < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } 
        
        else if (valor > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
       
        
        return actual;
    }
    
    
    public ArrayList<Integer> buscarConRecorrido(int valor) {
        ArrayList<Integer> recorrido = new ArrayList<>();
        buscarRecursivo(raiz, valor, recorrido);
        return recorrido;
    }
    
    private boolean buscarRecursivo(NodoArbol actual, int valor, ArrayList<Integer> recorrido) {
        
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
    
    
    public boolean buscar(int valor) {
        return buscarSimple(raiz, valor);
    }
    
    private boolean buscarSimple(NodoArbol actual, int valor) {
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
    
    
    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }
    
    private NodoArbol eliminarRecursivo(NodoArbol actual, int valor) {
        
        if (actual == null) {
            return null;
        }
        
       
        if (valor < actual.dato) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.dato) {
            actual.derecho = eliminarRecursivo(actual.derecho, valor);
        } else {
           
            if (actual.izquierdo == null && actual.derecho == null) {
                return null;
            }
            
           
            if (actual.izquierdo == null) {
                return actual.derecho;
            }
            
         
            if (actual.derecho == null) {
                return actual.izquierdo;
            }
            
            
            int valorMinimo = encontrarMinimo(actual.derecho);
            actual.dato = valorMinimo;
            actual.derecho = eliminarRecursivo(actual.derecho, valorMinimo);
        }
        
        return actual;
    }
    
    private int encontrarMinimo(NodoArbol nodo) {
        if (nodo.izquierdo == null) {
            return nodo.dato;
        }
        return encontrarMinimo(nodo.izquierdo);
    }
    
    public void recorridoInOrder() {
        System.out.print("InOrder: ");
        inOrder(raiz);
        System.out.println();
    }
    
    private void inOrder(NodoArbol nodo) {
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
    
    private void preOrder(NodoArbol nodo) {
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
    
    private void postOrder(NodoArbol nodo) {
        if (nodo != null) {
            postOrder(nodo.izquierdo);
            postOrder(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }
}