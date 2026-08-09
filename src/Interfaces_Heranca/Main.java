package Interfaces_Heranca;

public class Main {
    public static void main(String[] args) {
        Retangulo meuRetangulo = new Retangulo(10, 5);
        Triangulo meuTriangulo = new Triangulo(10, 5);

        System.out.println("--- Cálculo de Áreas (Triângulo herdando de Retângulo) ---");
        System.out.println("Área do Retângulo (10x5): " + meuRetangulo.CalcularArea());
        System.out.println("Área do Triângulo (10x5): " + meuTriangulo.CalcularArea());
    }
}
