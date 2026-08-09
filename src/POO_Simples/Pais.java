package POO_Simples;

import java.util.ArrayList;
import java.util.List;

public class Pais {
    private String ISO;
    private String nome;
    private double populacao;
    private long dimensaoKm2;
    private List<Pais> vizinhos = new ArrayList<>();;

    public Pais(String ISO, String nome, long dimensaoKm2) {
        this.ISO = ISO;
        this.nome = nome;
        this.dimensaoKm2 = dimensaoKm2;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Pais)) {
            return false;
        }
        Pais outroPais = (Pais) obj;

        return this.ISO.equals(outroPais.ISO);
    }
    public double calcularDensidade(){
        return (populacao / dimensaoKm2);
    }
    public boolean ehVizinho(Pais outroPais) {
        return this.vizinhos.contains(outroPais);
    }
    public List<Pais> descobrirPaisesComuns(Pais outroPais){
        List<Pais> comuns = new ArrayList<>();
        for (Pais vizinho : this.vizinhos) {
            if (outroPais.ehVizinho(vizinho))
            {comuns.add(vizinho);}}
        return comuns;
    }













    public String getISO() {
        return ISO;
    }
    public void setISO(String ISO) {
        this.ISO = ISO;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPopulacao() {
        return populacao;
    }
    public void setPopulacao(double populacao) {
        this.populacao = populacao;
    }
    public long getDimensaoKm2() {
        return dimensaoKm2;
    }
    public void setDimensaoKm2(long dimensaoKm2) {
        this.dimensaoKm2 = dimensaoKm2;
    }

    public List<Pais> getVizinhos() {
        return vizinhos;
    }
}
