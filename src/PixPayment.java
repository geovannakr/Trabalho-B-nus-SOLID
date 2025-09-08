public class PixPayment implements PaymentMethod {
    @Override
    public void pay(double quantidade) {
        System.out.println("Pagando via PIX: R$" + quantidade);
    }
}
