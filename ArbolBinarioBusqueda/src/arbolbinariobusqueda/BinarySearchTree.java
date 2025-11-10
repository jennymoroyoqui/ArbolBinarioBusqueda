package arbolbinariobusqueda;

public class BinarySearchTree<T extends Comparable<T>> {

    private NodoArbolBinario<T> raiz;

    public BinarySearchTree() {
        raiz = null;
    }

    public boolean empty() {
        return raiz == null;
    }

    public void clear() {
        raiz = null;
    }

    public void insert(T dato) {
        raiz = insertRec(raiz, dato);
    }

    private NodoArbolBinario<T> insertRec(NodoArbolBinario<T> nodo, T dato) {
        if (nodo == null) {
            return new NodoArbolBinario<>(dato);
        }

        if (dato.compareTo(nodo.dato) < 0) {
            nodo.hijoIzq = insertRec(nodo.hijoIzq, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.hijoDer = insertRec(nodo.hijoDer, dato);
        }

        return nodo;
    }

    private static class Resultado<T> {

        NodoArbolBinario<T> nodo;
        boolean eliminado;

        Resultado(NodoArbolBinario<T> nodo, boolean eliminado) {
            this.nodo = nodo;
            this.eliminado = eliminado;
        }
    }
    
    public boolean remove(T dato) {
        Resultado<T> res = removeRec(raiz, dato);
        raiz = res.nodo;
        return res.eliminado;
    }

    private Resultado<T> removeRec(NodoArbolBinario<T> nodo, T dato) {
        if (nodo == null) {
            return new Resultado<>(null, false);
        }

        boolean eliminado = false;

        if (dato.compareTo(nodo.dato) < 0) {
            Resultado<T> res = removeRec(nodo.hijoIzq, dato);
            nodo.hijoIzq = res.nodo;
            eliminado = res.eliminado;
        } else if (dato.compareTo(nodo.dato) > 0) {
            Resultado<T> res = removeRec(nodo.hijoDer, dato);
            nodo.hijoDer = res.nodo;
            eliminado = res.eliminado;
        } else {
            eliminado = true;
            if (nodo.hijoIzq == null) {
                return new Resultado<>(nodo.hijoDer, true);
            }
            if (nodo.hijoDer == null) {
                return new Resultado<>(nodo.hijoIzq, true);
            }
            NodoArbolBinario<T> menor = findSmallestNode(nodo.hijoDer);
            nodo.dato = menor.dato;
            Resultado<T> res = removeRec(nodo.hijoDer, menor.dato);
            nodo.hijoDer = res.nodo;
        }

        return new Resultado<>(nodo, eliminado);
    }

    private NodoArbolBinario<T> findSmallestNode(NodoArbolBinario<T> nodo) {
        return nodo.hijoIzq == null ? nodo : findSmallestNode(nodo.hijoIzq);
    }

    public T getRootData() {
        if (raiz == null) {
            throw new RuntimeException("El arbol esta vacio");
        }
        return raiz.dato;
    }

    public int getHeight() {
        return getHeightRec(raiz);
    }

    private int getHeightRec(NodoArbolBinario<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(getHeightRec(nodo.hijoIzq), getHeightRec(nodo.hijoDer));
    }

    public int getNumberNodes() {
        return contarNodos(raiz);
    }

    private int contarNodos(NodoArbolBinario<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.hijoIzq) + contarNodos(nodo.hijoDer);
    }

    public String toStringInOrder() {
        StringBuilder sb = new StringBuilder("[");
        construirInOrden(raiz, sb);
        if (sb.length() > 1) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append("]");
        return sb.toString();
    }

    private void construirInOrden(NodoArbolBinario<T> nodo, StringBuilder sb) {
        if (nodo != null) {
            construirInOrden(nodo.hijoIzq, sb);
            sb.append(nodo.dato).append(", ");
            construirInOrden(nodo.hijoDer, sb);
        }
    }

    public void mostrarInOrden() {
        System.out.print("[ ");
        mostrarInOrdenRec(raiz);
        System.out.println("]");
    }

    private void mostrarInOrdenRec(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            mostrarInOrdenRec(nodo.hijoIzq);
            System.out.print(nodo.dato + " ");
            mostrarInOrdenRec(nodo.hijoDer);
        }
    }
}
