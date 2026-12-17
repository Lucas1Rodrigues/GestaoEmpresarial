public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto(101,"Notebook",3500.00,10);

        p1.setNome("    ");
        p1.setPreco(-199);
        p1.setPreco(3800);

        p1.removerEstoque(12);
        p1.adicionarEstoque(2);
        p1.removerEstoque(5);


        System.out.println(p1);
    }
}