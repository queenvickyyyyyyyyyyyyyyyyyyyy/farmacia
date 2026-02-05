public class Fralda extends CuidadosBebe {

    private String tamanho; // P, M, G, XG

    public Fralda(int codigo, String nome, double preco, int quantidade,
                  String faixaEtaria, boolean hipoalergenico, String marca,
                  String tamanho) {

        super(codigo, nome, preco, quantidade, faixaEtaria, hipoalergenico, marca);
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    @Override
    public String getTipo() {
        return "Cuidados com o Bebê - Fralda";
    }

    @Override
    public String toString() {
        return super.toString() +
               " | Tamanho: " + tamanho;
    }
}
