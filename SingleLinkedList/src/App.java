public class App {
    public static void main(String[] args) throws Exception {
        SinglyLinkedlist list= new SinglyLinkedlist();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        list.printList();
        System.out.println();

        list.remove(3);
        list.printList();
        System.out.println(list.contiene(1)+"");
        //un elemento qeu me diga cuantos 1 tiene por ejemplo

    }
}
