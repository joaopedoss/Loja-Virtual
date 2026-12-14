import java.util.*;

public class PedidoService {
    Map<Integer, Pedido> pedido = new HashMap<>();

    public Pedido criarPedido(String email) {
        Pedido p = new Pedido(email);
        pedido.put(p.getId(), p);
        return p;
    }

    public void relatorio() {
        Map<Status, Integer> sa = new HashMap<>();
        for (Pedido p : pedido.values()) {
            sa.put(p.getStatus(), sa.getOrDefault(p.getStatus(), 0) + 1);
        }

        System.out.println("Pedido por Status");
        for (Status s : sa.keySet()) {
            System.out.println(s + ": " + sa.get(s));
        }

        double fat = 0;
        for (Pedido p : pedido.values()) {
            if (p.getStatus() == Status.PAGO || p.getStatus() == Status.ENVIADO) {
                fat += p.calcularTotal();
            }
        }

        System.out.printf("%n=== Faturamento ===%nR$ %.2f%n", fat);

        Map<String, Integer> ha = new HashMap<>();

        for (Pedido p : pedido.values()) {
            if (p.getStatus() == Status.CANCELADO) {
                continue;
            }
            for (ListaP item : p.getItens()) {
                String nome = item.getProduto().getNome();
                ha.put(nome, ha.getOrDefault(nome, 0) + item.getQuantidade());
            }

        }

        List<Map.Entry<String, Integer>> ranking = new ArrayList<>(ha.entrySet());
        ranking.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("\n=== Top 3 produtos ===");
        int limite = Math.min(3, ranking.size());
        for (int i = 0; i < limite; i++) {
            Map.Entry<String, Integer> e = ranking.get(i);
            System.out.println(e.getKey() + " - " + e.getValue() + " unidades");
        }
    }

}