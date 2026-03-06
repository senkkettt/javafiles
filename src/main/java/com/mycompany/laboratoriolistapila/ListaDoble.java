package com.mycompany.laboratoriolistapila;
import nodos.DobleNodo;


public class ListaDoble<T> {
        private DobleNodo<T> cabeza;
        private DobleNodo<T> cola;
        private int size;
        
        public ListaDoble(){
            this.cabeza = null;
            this.cola = null;
            this.size = 0;
        }
        
        public void agregarInicio(T valor){
            DobleNodo<T> nuevoNodo = new DobleNodo<>(valor);
            
            if(size == 0){
                cabeza = nuevoNodo;
                cola = nuevoNodo;
            } else{
                nuevoNodo.siguiente = cabeza;
                cabeza.anterior = nuevoNodo;
                cabeza = nuevoNodo;
            }
            size ++;
        }
        
        public void agregarFinal(T valor){
            DobleNodo<T> nuevoNodo = new DobleNodo<>(valor);
            
            if(size == 0){
                cabeza = nuevoNodo;
                cola = nuevoNodo;
            }else{
                cola.siguiente = nuevoNodo;
                nuevoNodo.anterior = cola;
                cola = nuevoNodo;
            }
            size++;
        }
        
        public T removerFinal(){
            if(size == 0){
                throw new IllegalStateException("No se puede eliminar porque la lista esta vacia.");
            }
            
            T removido = cola.dato;
            
            if(size == 1){
                cabeza = null;
                cola = null;
            }else{
                cola = cola.anterior;
                cola.siguiente = null;
            }
            size--;
            return removido;
        }
        
        public int size(){
            return size;
        }
        
        public String Imprimir(){
            StringBuilder sb = new StringBuilder();
            sb.append(" [ ");

            DobleNodo<T> actual = cabeza;
            while (actual != null) {
            sb.append(actual.dato);
            actual = actual.siguiente;
            if (actual != null) sb.append(" -> ");
        }
        sb.append(" ] ");
        return sb.toString();
        }
    }

