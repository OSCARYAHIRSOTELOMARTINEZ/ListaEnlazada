public class ListaEnlazada {
    public Node head;

    public ListaEnlazada(){
        head = null;
    }

    public void insertAtStart(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        this.head = newNode;
    }

    public void insertAtLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }else{
            Node aux = head;
            while(aux.next != null){
                aux = aux.next;
            }
            aux.next = newNode;
        }
    }

    public void mostrar(){
        Node aux = head;
        while(aux != null){
            System.out.print(aux.data + " ");
            aux = aux.next;
        }
        System.out.println();
    }

    public int contar(){
        int total = 0;
        Node aux = head;
        while(aux != null){
            total += 1;
            aux = aux.next;
        }
        return total;
    }

    public boolean buscar(int dato){
        Node aux = head;
        while(aux != null){
            if(aux.data == dato){
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    public int mayor(){
        int grande = head.data;
        Node aux = head;
        while(aux != null){
            if(aux.data > grande){
                grande = aux.data;
            }
            aux = aux.next;
        }
        return grande;
    }
}
