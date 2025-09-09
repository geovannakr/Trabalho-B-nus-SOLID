public class StudentDiscountPolicy implements DiscountPolicy {

    @Override
    public double applyDiscount (double total, Customer customer){
        return customer.isStudent() ? total * 0.95 : total;
    
    }
    
}
