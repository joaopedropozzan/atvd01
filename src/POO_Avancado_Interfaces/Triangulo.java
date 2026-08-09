package POO_Avancado_Interfaces;

public class Triangulo implements Forma {

    private int largura;
    private int altura;


    public Triangulo(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }


    @Override
    public int CalcularArea() {
        return (largura * altura) / 2;
    }
}
