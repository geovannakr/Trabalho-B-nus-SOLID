public class MealCardPayment  implements PaymentMethod{
    @Override
    public void pay(double quantidade){
        System.out.println("Pagando via vale refeição R$" + quantidade);
    }
}
