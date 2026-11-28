package Pilas_Colas;

public class Cola {
    private Nodo frente;
    private Nodo final_;
    private int tamano = 0;

    public Cola() {
        this.frente = null;
        this.final_ = null;
        this.tamano = 0;
    }

    public void enqueue(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (isEmpty()) {
            frente = nuevo;
        } else {
            final_.setSiguiente(nuevo);
        }
        final_ = nuevo;
        tamano++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        int dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            final_ = null;
        }
        tamano--;
        return dato;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.getDato();
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public int size() {
        return tamano;
    }
}
