public class NoDIscountPolicy implements DiscountPolicy {
    @Override
    public double applyDiscount (double total, Customer customer){
        return total;
    }
}
