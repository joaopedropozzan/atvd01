package POO_Avancado;

public class Triangulo extends Forma {

    public Triangulo(int largura, int altura) {
        super(largura, altura);
    }

    @Override
    public int CalcularArea() {

        return (largura * altura) / 2;
    }
}
