package Interfaces_Heranca;

public class Triangulo extends Retangulo {

    public Triangulo(int largura, int altura) {
        super(largura, altura);
    }

    // Sobrescrita do método CalcularArea
    @Override
    public int CalcularArea() {
        return super.CalcularArea() / 2;
    }
}

