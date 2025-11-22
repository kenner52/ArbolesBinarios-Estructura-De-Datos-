package com.mycompany.arbolesbinarios;

public class NodoCaracter {
    char dato;
    NodoCaracter izquierdo;
    NodoCaracter derecho;
    
    public NodoCaracter(char dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}