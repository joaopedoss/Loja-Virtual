import java.util.*;

public class ServiceProduto {
    Map<String, Produto> a = new HashMap<>();

    public void gerarCodigo(Produto produto) {
        String cod = normalizar(produto.getCodigo());

        if (cod.isEmpty()) {
            throw new IllegalArgumentException("O código está nulo");
        }

        if (a.containsKey(cod)) {
            throw new IllegalArgumentException("Codigo já existe: " + cod);
        }

        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio");
        }

        if (produto.getPreco() <= 0.00) {
            throw new IllegalArgumentException("O preço não pode ser zero");
        }
        a.put(cod, produto);
    }
    private String normalizar(String cod) {
        return cod == null ? "" : cod.trim().toUpperCase();
    }
}