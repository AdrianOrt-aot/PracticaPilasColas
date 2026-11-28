package Pilas_Colas;

public class Pila {
    private Nodo tope;
    private int tamano = 0;

    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamano++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        int dato = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return dato;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public int size() {
        return tamano;
    }
}
