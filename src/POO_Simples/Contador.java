package POO_Simples;

public class Contador {
    private int contador;

    public Contador(int contador) {
        this.contador = contador;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public void zerar(){
        contador = 0;
    }
    public void incrementar(int valor){
        contador += valor;
    }
    public int retornarContador(){
        return getContador();
    }
}
