package mx.edu.itses.ybee.listasenlazadas.listasenlazadas;

public class Nodo {
    int dato;
    Nodo siguiente;
    
    //constructor para inicializar el nodo con un valor
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
}
