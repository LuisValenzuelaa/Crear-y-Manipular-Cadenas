/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package crear_y_manipular_cadenas; //paquete actual
import java.util.*; //librería para poder usar colecciones de datos, importamos todo
/**
 *
 * @author Luis
 */
public class Ejemplo{ //Clase que contiene al método main
    public static void main(String[] args){ //Clase main, recibe parámetros tipo string, no devuelve datos
        List<String> lista = new LinkedList<String>(); //Creación de una lista que acepta datos tipo string
        lista.add("María");//Agregar a la lista (al final de esta) el elemento que está entre comillas
        lista.add("Pedro");
        lista.add("Jose");
        lista.add("Marcos");
        Iterator<String> it = lista.iterator(); //Se crea un iterador que recorrerá nuestra lista de nombres
        while (it.hasNext()) {//Mientras haya un elemento siguiente en la lista, imprimirá ese elemento siguiente
            System.out.println(it.next());
        }
        lista.remove("Pedro");//Quitar el elemento de la lista de nombres
        System.out.println("Pedro borrado"); //Mensaje que confirma la acciónd e la línea anterior
        ListIterator<String> it2 = lista.listIterator(lista.size());//A diferencia de iterator normal, ListIterator sí permite recorrer hacia atrás la lista
        while(it2.hasPrevious()){//Imprime los elementos de la lista pero en orden inverso (comenzando del último)
            System.out.println(it2.previous());
        }
    }
}