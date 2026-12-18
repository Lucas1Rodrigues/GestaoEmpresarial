public class Main {
    public static void main(String[] args) {
        //Crie três objetos Produto.
        Produto p1 = new Produto(101, "Notebook", 3500.00, 10);
        Produto p2 = new Produto(102, "Mouse", 80.00, 50);
        Produto p3 = new Produto(103, "Teclado", 150.00, 30);

        //Crie um objeto Estoque.
        Estoque estoqueLoja1 = new Estoque();

        estoqueLoja1.adicionarProduto(p1);
        estoqueLoja1.adicionarProduto(p2);
        estoqueLoja1.adicionarProduto(p3);
        //Tente cadastrar novamente um produto com código repetido.
        Produto p4 = new Produto(101,"Placa mãe",300,2);
        estoqueLoja1.adicionarProduto(p4);

        //Busque um produto pelo código.
        estoqueLoja1.buscarProdutoPorCodigo(102);

        //Remova um produto pelo código.
        estoqueLoja1.removerProdutoPorCodigo(101);

        //Quando não encontrar um produto, exiba uma mensagem antes de retornar null.
        estoqueLoja1.buscarProdutoPorCodigo(200);
    }
}