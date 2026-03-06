package pila;
import nodos.Nodo;

public class Pila<T> {
    private Nodo<T> tope;
    private int size;
    
    public Pila(){
        this.tope = null;
        this.size = 0;
    }
    
    public void push(T valor){
        Nodo<T> nuevoNodo = new Nodo<>(valor);
        nuevoNodo.siguiente = tope;
        tope = nuevoNodo;
        size++;
    }
    
    public T pop(){
        if(isEmpty()){
            throw new IllegalStateException("No se puede desapilar: No hay elementos en la pila.");
        }
        T removido = tope.dato;
        tope = tope.siguiente;
        size--;
        return removido;
    }
    
    public T peek(){
        if(isEmpty()){
            throw new IllegalStateException("No hay elementos que mostrar en la pila.");
        }
        return tope.dato;
    }
    
    public boolean isEmpty(){
        return size == 0;
    }
    
    public int size(){
        return size;
    }
    
    public String Imprimir(){
        StringBuilder sb = new StringBuilder();
        sb.append(" [ ");
        Nodo<T> actual = tope;
        while(actual != null){
            sb.append(actual.dato);
            actual = actual.siguiente;
            if(actual != null)sb.append(" -> ");
            }
        sb.append(" ] ");
        return sb.toString();
        }
    }
