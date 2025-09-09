public class Container {
    public CheckoutService createCheckoutService() {
        
        DiscountPolicy discountPolicy = new StudentDiscountPolicy();
        PricingService pricingService = new PricingService(discountPolicy);

        PaymentMethod paymentMethod = new PixPayment();
        RepositoryOrder repository = new BaseOrderRepository();
        Notifier notifier = new EmailNotifier();

        return new CheckoutService(pricingService, paymentMethod, repository, notifier);
    }
}