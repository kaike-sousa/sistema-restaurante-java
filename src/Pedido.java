import java.util.ArrayList;

public class Pedido {

    private int numeroPedido;
    private String cliente;
    private ArrayList<Prato> listaDePratos;
    private double total;

    public Pedido(int numeroPedido, String cliente) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.listaDePratos = new ArrayList<>();
        this.total = 0;
    }

    // Adicionar prato
    public void adicionarPrato(Prato prato) {
        listaDePratos.add(prato);
        calcularTotal();
    }

    // Remover prato
    public void removerPrato(Prato prato) {
        listaDePratos.remove(prato);
        calcularTotal();
    }

    // Calcular total
    public void calcularTotal() {
        total = 0;
        for (Prato p : listaDePratos) {
            total += p.getPreco();
        }
    }

    // Visualizar pedido
    public void visualizarPedido() {
        System.out.println("Pedido Nº: " + numeroPedido);
        System.out.println("Cliente: " + cliente);
        System.out.println("Pratos:");

        for (Prato p : listaDePratos) {
            System.out.println(p);
        }

        System.out.println("Total: R$" + total);
    }
}