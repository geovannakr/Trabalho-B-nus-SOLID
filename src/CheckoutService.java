public class CheckoutService {
    private final PricingService pricingService;
    private final PaymentMethod paymentMethod;
    private final RepositoryOrder repositoryOrder ;
    private final Notifier notifier;

    public CheckoutService(
        PricingService pricingService,
        PaymentMethod paymentMethod,
        RepositoryOrder repositoryOrder,
        Notifier notifier
    ) {
        this.pricingService = pricingService;
        this.paymentMethod = paymentMethod;
        this.repositoryOrder = repositoryOrder;
        this.notifier = notifier;
    }

    public double checkout(Order order) {
        System.out.println("[Checkout] Iniciando pedido " + order.getId());

        double total = pricingService.calculateTotal(order);

        paymentMethod.pay(total);

        repositoryOrder.salvar(order.getId(), total);

        notifier.notificar(order.getCustomer().getEmail(), "Pedido aprovado: R$" + total);

        return total;
    }
}
