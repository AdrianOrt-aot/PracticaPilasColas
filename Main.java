package Pilas_Colas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Pila pila = new Pila();
        Cola cola = new Cola();

        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Operaciones de pila");
            System.out.println("2. Operaciones de cola");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    menuPila(pila, teclado);
                    break;

                case 2:
                    menuCola(cola, teclado);
                    break;

                case 0:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);

        teclado.close();
    }

    // Metodo para controlar las operaciones de la pila
    public static void menuPila(Pila pila, Scanner teclado) {
        int opcion;
        int dato;

        do {
            System.out.println("\n===== PILA =====");
            System.out.println("1. Insertar elemento (push)");
            System.out.println("2. Eliminar elemento (pop)");
            System.out.println("3. Consultar tope (peek)");
            System.out.println("4. Consultar tamaño");
            System.out.println("0. Regresar al menu principal");
            System.out.print("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();
                    pila.push(dato);
                    System.out.println("Elemento insertado");
                    break;

                case 2:
                    if (pila.isEmpty()) {
                        System.out.println("La pila esta vacia");
                    } else {
                        System.out.println("Elemento eliminado: " + pila.pop());
                    }
                    break;

                case 3:
                    if (pila.isEmpty()) {
                        System.out.println("La pila esta vacia");
                    } else {
                        System.out.println("Elemento del tope: " + pila.peek());
                    }
                    break;

                case 4:
                    if (pila.isEmpty()) {
                        System.out.println("La pila esta vacia");
                    } else {
                        System.out.println("La pila contiene elementos");
                    }
                    break;

                case 5:
                    System.out.println("Tamaño: " + pila.size());
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);
    }

    // Metodo para controlar las operaciones de la cola
    public static void menuCola(Cola cola, Scanner teclado) {
        int opcion;
        int dato;

        do {
            System.out.println("\n===== COLA =====");
            System.out.println("1. Insertar elemento (enqueue)");
            System.out.println("2. Eliminar elemento (dequeue)");
            System.out.println("3. Consultar frente (peek)");
            System.out.println("4. Verificar si esta vacia");
            System.out.println("5. Consultar tamaño");
            System.out.println("0. Regresar al menu principal");
            System.out.print("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();
                    cola.enqueue(dato);
                    System.out.println("Elemento insertado");
                    break;

                case 2:
                    if (cola.isEmpty()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        System.out.println("Elemento eliminado: " 
                                + cola.dequeue());
                    }
                    break;

                case 3:
                    if (cola.isEmpty()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        System.out.println("Elemento del frente: " 
                                + cola.peek());
                    }
                    break;

                case 4:
                    if (cola.isEmpty()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        System.out.println("La cola contiene elementos");
                    }
                    break;

                case 5:
                    System.out.println("Tamaño: " + cola.size());
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);
    }
}