package losarbolesdecedros;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Problema: 1871. Los árboles del Bosque de los Cedros Omega Up
 * @author Jorhsam Mora
 */
public class LosArbolesDeCedros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ABC arbol = new ABC();

        int f = sc.nextInt(); // F: cuantos frutos vienen en la siguiente linea
        for (int i = 0; i < f; i++) {
            arbol.agregar(new Numero(sc.nextInt()));
        }

        List<Integer> hojas = new ArrayList<>();
        arbol.recolectarHojas(arbol.getRaiz(), hojas);

        // Salida: H y luego los pesos de las hojas separados por espacio
        System.out.println(hojas.size());
        for (int i = 0; i < hojas.size(); i++) {
            if (i > 0) {
                System.out.print(" "); // espacio entre numeros, no antes del primero
            }
            System.out.print(hojas.get(i));
        }
        System.out.println();
    }
}
