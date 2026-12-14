public class ListaP {
    private Produto produto;
    private int quantidade;

    public ListaP(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double disconto() {
        double sub = produto.getPreco() * quantidade;
        double fac;

        switch (produto.getCat()) {
            case ROUPA:
                fac = 0.90;
                break;
            case ELETRONICO:
                fac = 0.95;
                break;
            default:
                fac = 1;
                break;
        }
        return sub * fac;
    }
}