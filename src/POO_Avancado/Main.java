package POO_Avancado;

import POO_Avancado.Data;

public class Main {
    public static void main(String[] args) {
        //criei
        Data minhaData = new Data(1, 8, 2017);

        // dia mes ano
        minhaData.DefinirFormato("dd/mm/aaaa");
        System.out.print("Formato i: ");
        minhaData.Imprimir();

        // dia mes ano
        minhaData.DefinirFormato("dddd/m/aaaa");
        System.out.print("Formato ii: ");
        minhaData.Imprimir();

        // dia mes ano com dois ponto
        minhaData.DefinirFormato("d:m:aa");
        System.out.print("Formato iii: ");
        minhaData.Imprimir();

        // ano mes dia bugado
        minhaData.DefinirFormato("aaa/m/d");
        System.out.print("Formato iv: ");
        minhaData.Imprimir();

        // erro de ano
        System.out.println("\nTentando atribuir mês 13:");
        minhaData.setMes(13); // sai dai 13




        /// Execução dos exercicios baseados na classe Forma ///

        Forma meuRetangulo = new Retangulo(10, 5);
        Forma meuTriangulo = new Triangulo(10, 5);

        System.out.println("--- Cálculo de Áreas ---");
        System.out.println("Área do Retângulo (10x5): " + meuRetangulo.CalcularArea());
        System.out.println("Área do Triângulo (10x5): " + meuTriangulo.CalcularArea());
}}