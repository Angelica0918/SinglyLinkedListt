public class Nodo {//fabrica de crear vagones 

    int data;
    Nodo next;//su valor es nulo
    //si no inicializas  y no esprimirtivo es nulo
    public Nodo(int data){
        this.data=data;
        this.next=null;//opcional pero no esta mal que lo pongas para que no se te olivde 
        //que la referencia al instanciarlo es null
        //es el primero y a la vez el ultimo pero es nulo
    }
}