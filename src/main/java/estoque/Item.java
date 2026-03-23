package estoque;

public class Item {
    private String nome;
    private String unidade;
    private double quantidade;
    private double valor;


    public Item(String nome, String unidade, double quantidade, double valor) {
        setNome(nome);
        setUnidade(unidade);
        setQuantidade(quantidade);
        setValor(valor);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome.trim().isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor <0){
            throw new IllegalArgumentException("Valor invalido");
        }

        this.valor = valor;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        if(quantidade < 0){
            throw  new IllegalArgumentException("Quantidade invalida");
        }

        this.quantidade = quantidade;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }
}
