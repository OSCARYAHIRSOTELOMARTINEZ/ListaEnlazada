public class Ejercicio2 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertAtStart(30);
        lista.insertAtStart(20);
        lista.insertAtStart(10);
        lista.insertAtLast(40);

        lista.mostrar();

        if(lista.buscar(30)){
            System.out.println("30 si esta");
        }else{
            System.out.println("30 no esta");
        }

        if(lista.buscar(99)){
            System.out.println("99 si esta");
        }else{
            System.out.println("99 no esta");
        }
    }
}
