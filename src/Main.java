public class Main {

    public static void main(String[] args) {

        Prato p1 = new Prato("Pizza", 35.0, "Pizza de calabresa");
        Prato p2 = new Prato("Hambúrguer", 25.0, "Hambúrguer artesanal");
        Prato p3 = new Prato("Suco", 8.0, "Suco natural de laranja");

        Pedido pedido = new Pedido(1, "Kaike");

        pedido.adicionarPrato(p1);
        pedido.adicionarPrato(p2);
        pedido.adicionarPrato(p3);

        pedido.visualizarPedido();

        pedido.removerPrato(p3);

        System.out.println("\nApós remover um prato:\n");

        pedido.visualizarPedido();
    }
}