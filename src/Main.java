import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

       
        // add bonus
        Container container = new Container();
        CheckoutService checkout = container.createCheckoutService();

        Order order = criarPedidoDeExemplo();
        /*CheckoutService checkout = new CheckoutService(
            new PricingService(),
            new PixPayment(), 
            new BaseOrderRepository(),
            new EmailNotifier()
        );*/

        double total = checkout.checkout(order);
        System.out.println("Total pago: R$" + total);
    }

    private static Order criarPedidoDeExemplo() {
        Customer customer = new Customer("teste2025@exemplo.com", true);

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem("Livro Java", 120.0, 1));
        items.add(new OrderItem("Caneta", 5.0, 3));

        return new Order("343445PG", items, customer);
    }
}

