public class Ejercicio3 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertAtLast(25);
        lista.insertAtLast(60);
        lista.insertAtLast(15);
        lista.insertAtLast(40);

        lista.mostrar();
        System.out.println("El mayor: " + lista.mayor());
    }
}
