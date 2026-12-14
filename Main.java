public class Main {
    public static void main(String[] args) {
        ServiceProduto produtos = new ServiceProduto();
        PedidoService pedidos = new PedidoService();

        // ===== 1. Cadastrar produtos válidos =====
        Produto fone = new Produto("P001", "Fone", 200.00, 10, Categoria.ELETRONICO);
        produtos.gerarCodigo(fone);
        Produto camiseta = new Produto("poo2", "Camiseta", 300.22, 10, Categoria.ROUPA);
        produtos.gerarCodigo(camiseta);
        Produto cafe = new Produto("POO3 ", "Cafe", 100.22, 60, Categoria.ALIMENTO);
        produtos.gerarCodigo(cafe);
        // TODO: Camiseta (P002, 50.00, 20, ROUPA)
        // TODO: Café (P003, 30.00, 5, ALIMENTO)

        // ===== 2. Produtos inválidos (cada um com try/catch) =====
        System.out.println("=== Produtos inválidos ===");
        try {
            produtos.gerarCodigo(new Produto(" p001 ", "Fone 2", 100.00, 5, Categoria.ELETRONICO));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        try {
            produtos.gerarCodigo(new Produto(" poo5", "Camiseta 2", -150.55, 6, Categoria.ROUPA));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        try {
            produtos.gerarCodigo(new Produto("lplp", "", 15,  6, Categoria.ROUPA));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        // TODO: produto com preço -10
        // TODO: produto com nome ""

        // ===== 3. Criar pedidos e adicionar itens =====
        Pedido p1 = pedidos.criarPedido("ana@email.com");
        p1.adicionarItem(fone, 2);
        p1.adicionarItem(camiseta, 3);
        Pedido p2 = pedidos.criarPedido("bruno@gmail.com");
        p2.adicionarItem(cafe, 1);
        try {
            p2.adicionarItem(cafe, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        Pedido p3 = pedidos.criarPedido("carla@gmail.com");
        p3.adicionarItem(camiseta, 1);
        Pedido p4 = pedidos.criarPedido("");
        // TODO: p1 + 3 camisetas
        // TODO: p2 (bruno) + 1 café
        // TODO: p2 + 10 cafés DENTRO de try/catch (deve dar erro de estoque)
        // TODO: p3 (carla) + 1 camiseta
        // TODO: p4 (vazio) -> tentar pagar DENTRO de try/catch (deve dar erro)

        // ===== 4. Fluxo =====
        System.out.println("\n=== Fluxo ===");
        p1.pag();
        p1.enviar();
        try {
            p1.cancelar();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            p3.enviar();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        p2.pag();
        p3.cancelar();

        // TODO: enviar p1
        // TODO: cancelar p1 DENTRO de try/catch (deve dar erro)
        // TODO: pagar p2
        // TODO: enviar p3 DENTRO de try/catch (deve dar erro, porque está ABERTO)
        // TODO: cancelar p3

        // ===== 5. Totais =====
        System.out.println("\n=== Totais ===");
        System.out.printf("Pedido 1: R$ %.2f%n", p1.calcularTotal());
        System.out.printf("Pedido 2: R$ %.2f%n", p2.calcularTotal());
        // TODO: Pedido 2

        // ===== 6. Estoque final =====
        System.out.println("\n=== Estoque final ===");
        System.out.println(fone.getNome() + ": " + fone.getEstoque());
        System.out.println(camiseta.getNome() + ": " + camiseta.getEstoque());
        System.out.println(cafe.getNome() + ": " + cafe.getEstoque());
        // TODO: camiseta e café

        // ===== 7. Relatório =====
        pedidos.relatorio();
    }
}