public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int qtd_estoque;

    public Produto(int codigo, String nome, double preco, int qtd_estoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.qtd_estoque = qtd_estoque;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQtd_estoque() {
        return qtd_estoque;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Você nao pode digitar valores vazios! ");
        } else {
            this.nome = nome.trim();
        }
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("O preço deve ser maior que zero!");
        } else {
            this.preco = preco;
        }
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade deve ser maior que zero!");
        } else {
            this.qtd_estoque += quantidade;
        }
    }

    public void removerEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade deve ser maior que zero!");
        } else if (this.qtd_estoque < quantidade) {
            System.out.println("A quantidade de estoque é menor que a quantidade removida!");
        } else {
            this.qtd_estoque -= quantidade;
        }
    }

    @Override
    public String toString() {
        return "Codigo: " + this.codigo
                + "\nNome: " + this.nome
                + "\nPreço: " + this.preco
                + "\nQuantidade estoque: " + this.qtd_estoque;
    }
}