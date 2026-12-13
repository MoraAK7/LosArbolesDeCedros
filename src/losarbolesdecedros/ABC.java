package losarbolesdecedros;

import java.util.List;

/*
 *
 * Arbol binario de cedros
 */
public class ABC {

    private Nodo raiz;

    public Nodo getRaiz() {
        return raiz;
    }

    public void agregar(Numero num) {
        Nodo n = new Nodo(num);

        if (num.getNum() <= 0) {
            System.out.println("Error: " + num.getNum() + " no es un entero positivo mayor a cero. No se inserta.");
            return;
        }

        if (raiz == null) {
            raiz = n;
        } else {
            Nodo aux = raiz;
            while (true) {
                if (num.getNum() < aux.getDato().getNum()) {// Si el numero nuevo es MENOR que donde estoy (aux), va a la Izq
                    if (aux.getIzq()==null) {// Si la izquerda esta vacia entonces
                        aux.setIzq(n);// Lo guarda en la izquierda
                        break;
                        
                    } else {
                        // si no esta vacio, el aux apunta al lado izquierdo y vuelve a preguntar
                        aux = aux.getIzq();
                    }

                }else {//Der (Mayor o IGUAL): los repetidos van a la derecha, como en el dibujo del problema
                    if(aux.getDer()==null){
                        aux.setDer(n);
                        break;
                    }else {
                        aux = aux.getDer();
                    }
                    
                }
            }
        }

    }

    /*
     * Recorre el arbol y guarda en la lista los valores de las HOJAS
     * (nodos sin hijo izquierdo ni derecho), de menor a mayor.
     */
    public void recolectarHojas(Nodo nodo, List<Integer> hojas) {
        if (nodo == null) {          // 1. No hay nodo: no hay nada que revisar
            return;
        }
        if (nodo.getIzq() == null && nodo.getDer() == null) { // 2. Sin hijos = hoja
            hojas.add(nodo.getDato().getNum());
            return;
        }
        recolectarHojas(nodo.getIzq(), hojas); // 3. Primero la izquierda (menores)...
        recolectarHojas(nodo.getDer(), hojas); //    ...luego la derecha (mayores)
    }

}
