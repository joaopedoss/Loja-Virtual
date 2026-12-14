public class Produto {
    private String codigo;
    private String nome;
    private double preco;
    private int estoque;
    private Categoria cat;

    public Produto(String codigo, String nome, double preco, int estoque, Categoria cat) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.cat = cat;
    }

    public Categoria getCat() {
        return cat;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getEstoque() {
        return estoque;
    }

    public double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }


    public void baixarEstoque(int quant) {
        this.estoque = this.estoque - quant;
    }
    public void aumentarEstoque(int quant) {
        this.estoque = this.estoque + quant;
    }

}