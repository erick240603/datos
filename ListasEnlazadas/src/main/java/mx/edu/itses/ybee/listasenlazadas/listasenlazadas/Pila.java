package mx.edu.itses.ybee.listasenlazadas.listasenlazadas;

public class Pila {
    private Nodo tope;//ultimo elemento ingresado
    
    //agrega un elemto sobre el tope actual
    public void push(int dato) { 
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    //extrae y regresa el elemento del topoe 
    public int pop() {  
        if (tope == null) return -1;//indica que la pila esta vcia 
        int valor = tope.dato;
        tope = tope.siguiente;
        return valor;
    }

    //regresa el valor del tope sin extraerlo de la estructura
    public int peek() { 
        return (tope != null) ? tope.dato : -1;
    }
}



