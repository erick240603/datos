package mx.edu.itses.ybee.listasenlazadas.listasenlazadas;

public class Cola {
    private Nodo frente, fin;//referencia al elemento mas antifguo y el mas reciente

    //agrega un elemto al final de la estructura
    public void enqueue(int dato) { 
        Nodo nuevo = new Nodo(dato);
        if (fin == null) {
            frente = fin = nuevo;
            return;
        }
        fin.siguiente = nuevo;
        fin = nuevo;
    }

    //extrea y retorna el primer elemento de la estructura
    public int dequeue() { 
        if (frente == null) return -1;
        int valor = frente.dato;
        frente = frente.siguiente;
        
        //si la cola queda vacia, se reinicia la referencia final 
        if (frente == null) fin = null;
        return valor;
    }

    //consulta el primer elemento de la fila sin retirarlo 
    public int front() { 
        return (frente != null) ? frente.dato : -1;
    }
}

