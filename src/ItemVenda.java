public class ItemVenda {
    private Produto produto;
    private int quantidadeVendidas;
    private double precoUnit;

    public ItemVenda(Produto produto, int quantidadeVendidas, double precoUnit){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao existe ou está vazio.");
        }
        if(quantidadeVendidas <= 0){
            throw new IllegalArgumentException("Quantidade nao pode ser igual ou inferior a zero!");
        }
        if (precoUnit <= 0){
            throw new IllegalArgumentException("Preco incompativel!");
        }

        this.produto = produto;
        this.quantidadeVendidas = quantidadeVendidas;
        this.precoUnit = precoUnit;
    }

    public double subtotal(){
        return this.precoUnit * this.quantidadeVendidas;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidadeVendidas() {
        return quantidadeVendidas;
    }

    public double getPrecoUnit() {
        return precoUnit;
    }
}
