package com.mycompany.laboratoriolistapila;
import nodos.Nodo;

  public class ListaSimple<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int size;

    public ListaSimple() {
      this.cabeza = null;
      this.cola = null;
      this.size = 0;
    }

    public void agregarInicio(T dato) {
      Nodo<T> nuevoNodo = new Nodo<>(dato);
      if (size == 0) {
        cabeza = nuevoNodo;
        cola = nuevoNodo;
      }else{
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
      }
      size++;
    }

    public void agregarFinal(T dato) {
      Nodo<T> nuevoNodo = new Nodo<>(dato);
      if (size == 0) {
        cabeza = nuevoNodo;
        cola = nuevoNodo;
      } else {
        cola.siguiente = nuevoNodo;
        cola = nuevoNodo;
      }
      size++;
    }

    public T removerInicio() {
      if (size == 0) {
        throw new IllegalStateException("Lista vacía: No se puede remover");
      }

      T removido = cabeza.dato;
      cabeza = cabeza.siguiente;
      size--;

      // Si quedo vacia
      if (size == 0) {
        cola = null;
      }
      return removido;
    }

    public boolean buscarValor(T dato) {
      Nodo<T> actual = cabeza;

      while (actual != null) {
        if (dato == actual.dato) return true;
        actual = actual.siguiente;
      }
      return false;
    }

    public int size() {
      return size;
    }

    public String Imprimir() {
      StringBuilder sb = new StringBuilder();
      sb.append(" [ ");

      Nodo<T> actual = cabeza;
      while (actual != null) {
        sb.append(actual.dato);
        actual = actual.siguiente;
        if (actual != null) sb.append(" -> ");
      }
      sb.append(" ] ");
      return sb.toString();
    }
  }