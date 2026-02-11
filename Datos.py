# Definición del Nodo: La base de todas las estructuras
class Nodo:
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None # Referencia al siguiente nodo

# 1. LISTA ENLAZADA SIMPLE 
class ListaEnlazada:
    def __init__(self):
        self.cabeza = None # Inicio de la lista

    def insertar_inicio(self, dato):
        # Complejidad O(1): Solo se cambia la referencia de la cabeza
        nuevo = Nodo(dato)
        nuevo.siguiente = self.cabeza
        self.cabeza = nuevo

    def insertar_final(self, dato):
        # Complejidad O(n): Se recorre hasta el último nodo
        nuevo = Nodo(dato)
        if not self.cabeza:
            self.cabeza = nuevo
            return
        actual = self.cabeza
        while actual.siguiente:
            actual = actual.siguiente
        actual.siguiente = nuevo

    def eliminar(self, valor):
        # Complejidad O(n): Busca el nodo para desconectarlo
        if self.cabeza and self.cabeza.dato == valor:
            self.cabeza = self.cabeza.siguiente
            return
        actual = self.cabeza
        while actual and actual.siguiente:
            if actual.siguiente.dato == valor:
                actual.siguiente = actual.siguiente.siguiente
                return
            actual = actual.siguiente

    def recorrer(self):
        # Complejidad O(n): Visita todos los elementos
        actual = self.cabeza
        while actual:
            print(f"{actual.dato} -> ", end="")
            actual = actual.siguiente
        print("None")

# 2. PILA (Stack - LIFO)
class Pila:
    def __init__(self):
        self.superior = None # Puntero al último en entrar

    def push(self, dato):
        # O(1): Inserta siempre al principio
        nuevo = Nodo(dato)
        nuevo.siguiente = self.superior
        self.superior = nuevo

    def pop(self):
        # O(1): Remueve el superior
        if not self.superior: return None
        dato = self.superior.dato # Guardamos el valor para retornarlo
        self.superior = self.superior.siguiente # Movemos el puntero al de abajo
        return dato

    def peek(self):
        # O(1): Solo muestra el valor superior
        return self.superior.dato if self.superior else None

#3. COLA (Queue - FIFO) 
class Cola:
    def __init__(self):
        self.frente = None # Puntero de salida
        self.final = None  # Puntero de entrada

    def enqueue(self, dato):
        # O(1): Inserta al final usando la referencia 'final'
        nuevo = Nodo(dato)
        if not self.final:
            self.frente = self.final = nuevo
            return
        self.final.siguiente = nuevo
        self.final = nuevo

    def dequeue(self):
        # O(1): Remueve del frente
        if not self.frente: return None
        dato = self.frente.dato
        self.frente = self.frente.siguiente
        if not self.frente: self.final = None
        return dato