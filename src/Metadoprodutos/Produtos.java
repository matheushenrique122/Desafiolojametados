package Metadoprodutos;

public class Produtos {
    // Atributos
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    // Construtor
    public Produtos(String nome, double preco, int quantidadeEstoque) {
        // BUG 1: Tem algo errado na forma como os atributos estão recebendo os parâmetros
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        // Regra de negócio: preço não pode ser negativo
        if (preco <= 0) {
            System.out.println("Aviso: O preço não pode ser negativo! Definindo como 0.");
            this.preco = 0;
        } else {
            this.preco = preco;
        }


    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Método para calcular o total em dinheiro desse produto no estoque
    // BUG 2: Preste atenção na assinatura deste método e no que ele deveria fazer
    public double calcularValorTotalEstoque() {
        double total = this.preco * this.quantidadeEstoque;
        return total;
    }
}