package Main;

import Metadoprodutos.Produtos;

public class Maintesteprodutos01 {
    public static void main(String[] args) {

        String curbStore;

        if (args != null && args.length > 0 && args[0] != null) {
            curbStore = args[0];
        } else {
            curbStore = "Loja Principal";
        }

        System.out.println("--- Bem-vindo ao sistema da " + curbStore + " --- \n");

        // Criando os produtos
        Produtos p1 = new Produtos("Camiseta Oversized", 120.00, 50);
        Produtos p2 = new Produtos("Calca Cargo", 180.00, 30);


        // Exibindo os dados usando os GETTERS
        // BUG 4: Tentei acessar o nome diretamente, mas o atributo é 'private'. Como resolve?
        System.out.println("Produto 1: " + p1.getNome() + " | Preço: R$" + p1.getPreco());
        System.out.println("Produto 2: " + p2.getNome() + " | Preço: R$" + p2.getPreco());

        // Exibindo o valor total do estoque de cada um
        System.out.println("Valor total de " + p1.getNome() + " em estoque: R$" + p1.calcularValorTotalEstoque());
        System.out.println("Valor total de " + p2.getNome() + " em estoque: R$" + p2.calcularValorTotalEstoque());

        System.out.println("\n--- Testando validação de preço negativo ---");
        // BUG 5: Quero mudar o preço da camiseta para um valor inválido usando o método correto. O que está errado aqui?
        p1.setPreco(-50.0);

        System.out.println("Novo preço da camiseta após teste: R$" + p1.getPreco());

    }
}