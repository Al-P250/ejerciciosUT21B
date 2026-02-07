package ejercicio10;

public class AtributosTipos implements Runnable{
    int tipo;
    public AtributosTipos(int atributo){
        tipo=atributo;
    }

    public void run() {
        if (tipo==1){
            for (int i = 1; i <=30; i++) {
                System.out.println(i);
            }
        } else if (tipo==2) {
            for (char c='a'; c<='z';c++){
                System.out.println(c);
            }
        }else {
            System.out.println("Tipo 1 o 2, animal");
        }

    }
}
