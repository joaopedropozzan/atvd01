package POO_Avancado;

public class Retangulo extends Forma {

    public Retangulo(int largura, int altura) {
        super(largura, altura);
    }
    @Override
    public int CalcularArea() {
        return largura * altura;
    }
}
