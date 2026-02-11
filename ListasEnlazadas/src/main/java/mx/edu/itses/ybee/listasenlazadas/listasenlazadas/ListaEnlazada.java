package mx.edu.itses.ybee.listasenlazadas.listasenlazadas;

public class ListaEnlazada {
    private Nodo cabeza; //primer elemento

    // pone un nuevo elemento al inicio   
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }
    
    //pone un nuevo elemento al final 
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) { cabeza = nuevo; return; }
        Nodo actual = cabeza;
        while (actual.siguiente != null) actual = actual.siguiente;
        actual.siguiente = nuevo;
    }

    // eliminacion de la primer ocurrencia de un valor especifico 
    public void eliminar(int valor) {
        if (cabeza == null) return;
        //Elemeto a eliminar es la cabeza
        if (cabeza.dato == valor) { cabeza = cabeza.siguiente; return; }
        
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato != valor) {
            actual = actual.siguiente;
        }
        //si encotro valor, se salta el nodo para desvincularlo de la memoria
        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
        }
    }

    // recorrido para vizualisar el estado actual de la estructura
    public void recorrer() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}




