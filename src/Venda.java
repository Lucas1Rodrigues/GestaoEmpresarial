import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Venda {

    private int codigo;
    private LocalDate data;
    private List<ItemVenda> itens = new ArrayList<>();

    public Venda(int codigo, LocalDate data) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Codigo inválido digite um valor acima de zero!");
        }
        if (data == null) {
            throw new IllegalArgumentException("Data inválida: está vazia!");
        }

        this.codigo = codigo;
        this.data = data;
    }

    public int getCodigo() {
        return codigo;
    }

    public LocalDate getData() {
        return data;
    }

    public List<ItemVenda> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void adicionarItem(ItemVenda item) {
        if (item == null) {
            throw new IllegalArgumentException("Item está vazio.");
        } else {
            itens.add(item);
        }
    }

    public double calcularTotal(){
            double acumulador = 0;
            for(ItemVenda i : itens){
                acumulador += i.subtotal();
            }
            return acumulador;

        }


    }





