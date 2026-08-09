package Interfaces_Heranca;

public class Retangulo {

    protected int largura;
    protected int altura;

    public Retangulo(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public int CalcularArea() {
        return largura * altura;
    }
}

