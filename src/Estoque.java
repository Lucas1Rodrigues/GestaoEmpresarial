import java.util.ArrayList;
import java.util.Iterator;

public class Estoque {
    private ArrayList<Produto> produtos = new ArrayList();

    public Estoque() {

    }

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            System.out.println("Produto inexistente!");
            return;
        }
        for (Produto p : produtos) {
            if (p.getCodigo() == produto.getCodigo()) {
                System.out.println("Produto com codigo ja existente!");
                return;
            }
        }
        produtos.add(produto);
        System.out.println( "Produto adicionado com sucesso! ");

    }

    public Produto buscarProdutoPorCodigo(int codigo) {
        for (Produto produto : produtos) {
            if (produto.getCodigo() == codigo) {
                System.out.println("Produto localizado com sucesso!");
                System.out.println(produto);
                return produto;
            }
        }
        System.out.println("Produto nao encontrado!");
        return null;
    }

    public void removerProdutoPorCodigo(Integer codigo){
            if (codigo == null){
                System.out.println("Codigo vazio, tente novamente!");
                return;
            }
            //Iterator
            Iterator<Produto> it = produtos.iterator();
            while (it.hasNext()) {
                Produto produto = it.next();
                if (produto.getCodigo() == codigo) {
                    it.remove();
                    System.out.println("Produto removido com sucesso!");
                    return;
                }
            }
        System.out.println("Produto nao encontrado!");
        }
    }


