package POO_Simples;

public class Main {
    public static void main(String[] args) {
        Pais brasil = new Pais("BRA", "Brasil", 8515767);
        brasil.setPopulacao(203000000L);

        Pais argentina = new Pais("ARG", "Argentina", 2780400);
        argentina.setPopulacao(46000000L);

        Pais uruguai = new Pais("URY", "Uruguai", 176215);
        uruguai.setPopulacao(3429000L);

        Pais paraguai = new Pais("PRY", "Paraguai", 406752);
        paraguai.setPopulacao(6704000L);

        Pais brasilClone = new Pais("BRA", "Cópia do Brasil", 0);

        brasil.getVizinhos().add(argentina);
        brasil.getVizinhos().add(uruguai);
        brasil.getVizinhos().add(paraguai);

        argentina.getVizinhos().add(brasil);
        argentina.getVizinhos().add(uruguai);
        argentina.getVizinhos().add(paraguai);

        System.out.println("### TESTANDO O CÓDIGO ###\n");

        System.out.println("--- Teste do Item C (Equals) ---");
        System.out.println("O objeto 'brasil' e 'brasilClone' são o mesmo país?");
        System.out.println("Resultado: " + brasil.equals(brasilClone));
        System.out.println("\n--- Teste do Item D (ehVizinho) ---");
        System.out.println("A Argentina é vizinha do Brasil?");
        System.out.println("Resultado: " + brasil.ehVizinho(argentina));

        System.out.println("\n--- Teste do Item E (Densidade) ---");

        System.out.printf("Densidade Populacional do Brasil: %.2f habitantes/km²\n", brasil.calcularDensidade());

        System.out.println("\n--- Teste do Item F (Vizinhos Comuns) ---");
        System.out.println("Quais países fazem fronteira TANTO com Brasil QUANTO com a Argentina?");

        for (Pais paisEmComum : brasil.descobrirPaisesComuns(argentina)) {
            System.out.println("- " + paisEmComum.getNome());
        }
    }
}