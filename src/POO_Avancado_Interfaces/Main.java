package POO_Avancado_Interfaces;

public class Main {
    public static void main(String[] args) {
        Forma meuRetangulo = new Retangulo(10, 5);
        Forma meuTriangulo = new Triangulo(10, 5);

        System.out.println("--- Cálculo de Áreas com Interfaces ---");
        System.out.println("Área do Retângulo (10x5): " + meuRetangulo.CalcularArea());
        System.out.println("Área do Triângulo (10x5): " + meuTriangulo.CalcularArea());
    }
}
