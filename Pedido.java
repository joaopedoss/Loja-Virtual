import java.util.*;

public class Pedido {
    private static  int contador = 0;
    private int id;
    private String email;
    private List<ListaP> listaPedidos = new ArrayList<>();
    private Status status;

    public Pedido(String email) {
        contador ++;
        this.id = contador;
        this.email = email;
        this.status = Status.ABERTO;
    }


    public int getId() {
        return id;
    }

    public List<ListaP> getItens() { return listaPedidos; }

    public String getEmail() {
        return email;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void adicionarItem(Produto product, int quant) {
        if (status != Status.ABERTO) {
            throw new IllegalArgumentException("Pedido não aberto");
        }

        if (quant <= 0) {
            throw new IllegalArgumentException("Quantiidade deve ser maior que zero");
        }

        if (product.getEstoque() < quant) {
            throw new IllegalArgumentException("Produto fora de estoque");
        }

        product.baixarEstoque(quant);
        listaPedidos.add(new ListaP(product, quant));
    }

    public double calcularTotal() {
        double t = 0;

        for (ListaP p : listaPedidos) {
            t += p.disconto();
        }

        if (t > 500.00) {
            t -= t * 0.05;
        }
        return t;
    }

    public void pag() {
        if (status != Status.ABERTO) {
            throw new IllegalArgumentException("Status invalido");
        }
        if (listaPedidos.isEmpty()) {
            throw new IllegalArgumentException("Não tem pedido");
        }
        status = Status.PAGO;
    }
    public void enviar() {
        if (status != Status.PAGO) {
            throw new IllegalArgumentException("Só é possível enviar pedido PAGO. Status atual: " + status);
        }
        status = Status.ENVIADO;
    }
    public void cancelar() {
        if (status == Status.ENVIADO) {
            throw new IllegalArgumentException("Pedido já ENVIADO não pode ser cancelado");
        }
        if (status == Status.CANCELADO) {
            throw new IllegalArgumentException("Pedido já está CANCELADO");
        }

        // devolve o estoque de cada item
        for (ListaP item : listaPedidos) {
            Produto produto = item.getProduto();
            produto.aumentarEstoque(item.getQuantidade());
        }

        status = Status.CANCELADO;
    }
}