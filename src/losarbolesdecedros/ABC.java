package losarbolesdecedros;

/*
 *
 * Arbol binario de cedros
 */
public class ABC {

    private Nodo raiz;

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
                if (aux.getDato().getNum() >= num.getNum()) {// Si donde estoy apuntando (aux) es mayor o igual que el numero nuevo, entonces a la Izq
                    if (aux.getIzq()==null) {// Si la izquerda esta vacia entonces
                        aux.setIzq(n);// Lo guarda en la izquierda
                        break;
                        
                    } else {
                        // si no esta vacio, el aux apunta al lado izquierdo y vuelve a preguntar
                        aux = aux.getIzq();
                    }

                }else {//Der (Mayor)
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

}
