public class Ejercicio1 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertAtLast(7);
        lista.insertAtLast(14);
        lista.insertAtLast(21);
        lista.insertAtLast(28);
        lista.insertAtLast(35);

        lista.mostrar();
        System.out.println("Nodos: " + lista.contar());
    }
}
