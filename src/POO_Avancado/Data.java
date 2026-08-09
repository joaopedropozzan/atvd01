package POO_Avancado;

public class Data {

    private int dia;
    private int mes;
    private int ano;
    private String formato;

    public Data(int dia, int mes, int ano) {
        this.ano = ano;
        this.mes= mes;
        this.dia= dia;
        this.formato = "dd/mm/aaaa";
    }


    public void setDia(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.dia = dia;
        } else {
            System.out.println("Erro: Dia inválido.");
        }
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        } else {
            System.out.println("Erro: Mês inválido. Deve ser entre 1 e 12.");
        }
    }

    public void setAno(int ano) {
        if (ano > 0) {
            this.ano = ano;
        } else {
            System.out.println("Erro: Ano inválido.");
        }
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAno() { return ano; }

    public void DefinirFormato(String formato) {
        this.formato = formato.toLowerCase();
    }

    public void Imprimir() {
        StringBuilder resultado = new StringBuilder();
        int i = 0;

        while (i < formato.length()) {
            char c = formato.charAt(i);

            if (c == 'd' || c == 'm' || c == 'a') {
                int count = 0;
                char caractereAtual = c;

                while (i < formato.length() && formato.charAt(i) == caractereAtual) {
                    count++;
                    i++;
                }
                if (caractereAtual == 'd') {
                    resultado.append(formatarNumero(this.dia, count, false));
                } else if (caractereAtual == 'm') {
                    resultado.append(formatarNumero(this.mes, count, false));
                } else if (caractereAtual == 'a') {
                    resultado.append(formatarNumero(this.ano, count, true));
                }
            } else {
                resultado.append(c);
                i++;
            }
        }

        System.out.println(resultado.toString());
    }


    private String formatarNumero(int valor, int tamanho, boolean isAno) {
        if (isAno && tamanho < 4) {
            valor = (int) (valor % Math.pow(10, tamanho));
        }
        String formatString = "%0" + tamanho + "d";
        return String.format(formatString, valor);
    }
}