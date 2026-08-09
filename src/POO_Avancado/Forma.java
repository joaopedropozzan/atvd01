package POO_Avancado;

public abstract class Forma {

    protected int largura;
    protected int altura;


    public Forma(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }
    public abstract int CalcularArea();
}
