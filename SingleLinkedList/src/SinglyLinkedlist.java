public class SinglyLinkedlist {
    private Nodo head;

    //metodo publico que no devuelve nada
    public void add (int data){
        //creacion de un nodo
        Nodo newNodo=new Nodo(data);
        //verificar si la lista esta vacia,entonces el nuevo nodo es el head
        if(head== null){
            head=newNodo;
            return;
        }//si la lista esta avcio la cabecera seriael nuevo nodo
        //en caso de que no este vacia la lista vamos a recorrer todos los nodos
        //hasta que tenga la referencia (next) en null
        Nodo current=head;
        while ((current.next!=null)) {
            current=current.next;//.next los va recorriendo 
        }
        //se agrega el nuevo nodo en la referencia del ultimo nodo 
        current.next=newNodo;//aHOra el c redirecciona a d y el d es nullo
    }
    //vamos a buscar si contiene cierto valor y lo vamos a recorrer
    public boolean contiene (int data){
        Nodo current= head;
        while (current!=null) {
            if (current.data==data) return true;
            current=current.next;
        }
        return false;
    }
    //elimininar un elemento por valor
    public void remove(int data){
        if(head==null) return;//si la lista esta vacia aqui termina

        if (head.data==data) {
            head=head.next;//es como si estuviaeras eliminando la cabecera
        }
        Nodo current=head;
        while (current.next!=null && current.next.data!=data) {
            current=current.next;
        }
        if (current.next!=null) {
            current.next=current.next.next;
        }
        
 }
        public void printList(){
            Nodo current = head;
            while (current!=null) {
                System.out.println(current.data);
                current=current.next;
            }
            System.out.println("null");
        }
   
}
