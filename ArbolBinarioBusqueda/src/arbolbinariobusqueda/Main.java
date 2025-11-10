package arbolbinariobusqueda;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree<Integer> arbol = new BinarySearchTree<>();
        int opcion;

        do {
            System.out.println("\n MENU ");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Eliminar nodo");
            System.out.println("3. Mostrar recorrido in-orden");
            System.out.println("4. Mostrar altura del arbol");
            System.out.println("5. Mostrar numero de nodos");
            System.out.println("6. Mostrar dato de la raiz");
            System.out.println("7. Verificar si el arbol esta vacio");
            System.out.println("8. Limpiar arbol");
            System.out.println("9. Ejecutar pruebas automaticas simular JUnit");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = sc.nextInt();

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Ingresa el valor a insertar: ");
                        int valor = sc.nextInt();
                        arbol.insert(valor);
                        System.out.println("Nodo insertado correctamente");
                    }
                    case 2 -> {
                        System.out.print("Ingresa el valor a eliminar: ");
                        int valor = sc.nextInt();
                        boolean eliminado = arbol.remove(valor);
                        if (eliminado) {
                            System.out.println("Nodo eliminado correctamente");
                        } else {
                            System.out.println("El nodo " + valor + " no existe en el arbol");
                        }
                    }
                    case 3 -> {
                        System.out.print("Recorrido in-orden: ");
                        arbol.mostrarInOrden();
                    }
                    case 4 ->
                        System.out.println("Altura del arbol: " + arbol.getHeight());
                    case 5 ->
                        System.out.println("Numero de nodos: " + arbol.getNumberNodes());
                    case 6 ->
                        System.out.println("Dato de la raiz: " + arbol.getRootData());
                    case 7 ->
                        System.out.println(arbol.empty() ? "El arbol esta vacio " : "El arbol tiene nodos ");
                    case 8 -> {
                        arbol.clear();
                        System.out.println("Arbol limpiado correctamente");
                    }
                    case 9 ->
                        ejecutarPruebasSimuladas();
                    case 0 ->
                        System.out.println("Saliendo...");
                    default ->
                        System.out.println("opcion no valida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
        sc.close();
    }

    private static void ejecutarPruebasSimuladas() {
        System.out.println("\n PRUEBA AUTOMATICA ");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();

        System.out.println("Insertar valores: 8, 2, 9, 1, 4, 11");
        bst.insert(8);
        bst.insert(2);
        bst.insert(9);
        bst.insert(1);
        bst.insert(4);
        bst.insert(11);

        System.out.println("Recorrido in-orden actual: " + bst.toStringInOrder());
        System.out.println("Altura esperada: 3 - actual: " + bst.getHeight());
        System.out.println("Numero de nodos esperado: 6 - actual: " + bst.getNumberNodes());
        System.out.println("Dato raiz esperado: 8 - actual: " + bst.getRootData());

        System.out.println("\nEliminar 4, 8 y 9");
        bst.remove(4);
        bst.remove(9);
        bst.remove(8);

        System.out.println("Recorrido in-orden actual: " + bst.toStringInOrder());
        System.out.println("Altura actual: " + bst.getHeight());
        System.out.println("Numero de nodos actual: " + bst.getNumberNodes());
        System.out.println("Dato raiz actual: " + bst.getRootData());

        bst.clear();
        System.out.println("Arbol vacio: " + bst.empty());
        System.out.println("Todas las pruebas han sido completadas \n");
    }
}
