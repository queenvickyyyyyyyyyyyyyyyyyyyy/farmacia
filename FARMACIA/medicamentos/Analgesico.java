public class Analgesico extends Medicamento {

    public Analgesico(int codigo, String nome, double preco, int quantidade,
                      String principioAtivo, boolean necessitaReceita, String laboratorio) {

        super(codigo, nome, preco, quantidade, principioAtivo, necessitaReceita, laboratorio);
    }

    @Override
    public String getTipo() {
        return "Medicamento - Analgésico";
    }
}
