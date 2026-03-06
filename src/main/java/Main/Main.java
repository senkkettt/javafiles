package Main;

import com.mycompany.laboratoriolistapila.ListaSimple;
import com.mycompany.laboratoriolistapila.ListaDoble;
import pila.Pila;

public class Main {
    public static void main(String[] args){
    ListaSimple<Integer> lista1 = new ListaSimple<>();
    ListaDoble<String> lista2 = new ListaDoble<>();
    Pila pila = new Pila();    
        
    /*
        Coloque las últimas pruebas de remover en las listas para que pueda compilar correctamente el código, ya que me estaba
        dando problemas con las excepciones.
    */
    
      //Pruebas Lista Simple:
      lista1.agregarInicio(10);
      lista1.agregarInicio(5);
      System.out.println("Lista actual: " + lista1.Imprimir() + ", Tamaño actual: " + lista1.size());
      lista1.agregarFinal(20);
      System.out.println("Lista actual: " + lista1.Imprimir());
      System.out.println("Se encuentra el valor 10? "  + lista1.buscarValor(10));
      System.out.println("Se encuentra el valor 99? " + lista1.buscarValor(99));
      System.out.println("Dato removido: " + lista1.removerInicio() + ", Cola después de remover el inicio: " + lista1.Imprimir());
      System.out.println("Dato removido: " + lista1.removerInicio() + ", Cola después de remover el inicio: " + lista1.Imprimir());
      System.out.println("Dato removido: " + lista1.removerInicio() + ", Cola después de remover el inicio: " + lista1.Imprimir());
      //System.out.println("Dato removido: " + lista1.removerInicio() + ", Cola después de remover el inicio: " + lista1.Imprimir());
      
      //Pruebas ListaDobleEnlazada
      lista2.agregarFinal("A");
      lista2.agregarFinal("B");
      lista2.agregarInicio("Z");
      System.out.println("Lista Doble Enlazada");
      System.out.println("Lista actual: " + lista2.Imprimir() + ", Tamaño actual: " + lista2.size());
      System.out.println("Se ha removido el final: " + lista2.removerFinal() + ", Lista actual: " + lista2.Imprimir());
      System.out.println("Removeremos dos datos del final: " + lista2.removerFinal() + ", " + lista2.removerFinal() + ", Lista actual: " + lista2.Imprimir());
      //System.out.println("Dato removido: " + lista2.removerFinal());
      
      //Pruebas Pila
      System.out.println("Pila");
      pila.push(1);
      pila.push(2);
      pila.push(3);
      System.out.println("Tope de la pila: " + pila.peek());
      System.out.println("Dato removido 1: " + pila.pop() + ", Dato removido 2: " + pila.pop());
      System.out.println("Tope de la pila: " + pila.peek());
      System.out.println("La lista se encuentra vacia? " + pila.isEmpty());
      System.out.println("Dato removido: " + pila.pop());
      //System.out.println("Dato removido: " + pila.pop());
    }
}