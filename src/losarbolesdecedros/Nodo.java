package losarbolesdecedros;

/*
 * Clase De tipo nodo, esta clase tiene como funcion obtener el dato del "numero" y
 * Saber a quien tiene al lado Izq o der por el nodo
 */
public class Nodo {
    private Numero dato;
    private Nodo Izq, Der; 

    public Nodo(Numero dato) {
        this.dato = dato;
    }

    public Numero getDato() {
        return dato;
    }

    public void setDato(Numero dato) {
        this.dato = dato;
    }

    public Nodo getIzq() {
        return Izq;
    }

    public void setIzq(Nodo Izq) {
        this.Izq = Izq;
    }

    public Nodo getDer() {
        return Der;
    }

    public void setDer(Nodo Der) {
        this.Der = Der;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato + ", Izq=" + Izq + ", Der=" + Der + '}';
    }
    
}
