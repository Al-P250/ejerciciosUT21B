package ejercicio10;

public class Main {
    public static void main(String[] args) {
        AtributosTipos a=new AtributosTipos(1);
        AtributosTipos b=new AtributosTipos(2);
        Thread t1=new Thread(a);
        t1.start();
        Thread t2=new Thread(b);
        t2.start();
    }
}