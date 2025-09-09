public class PricingService {
    // mudança bonus 
    private final DiscountPolicy discountPolicy;
    public PricingService(DiscountPolicy discountPolicy){
        this.discountPolicy = discountPolicy;
    }

    //sem alteração
    public double calculateTotal(Order order) {
        double total = 0;
        for (OrderItem item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }

       /* if (order.getCustomer().isStudent()) {
            total *= 0.95;
        }*/

        return discountPolicy.applyDiscount(total,order.getCustomer());
    }
}