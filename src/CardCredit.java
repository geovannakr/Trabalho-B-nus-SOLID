public class CardCredit implements PaymentMethod {
    @Override
    public void pay(double quantidade) {
        System.out.println("Pagando via Cartão de Crédito: R$" + quantidade);
    }
}

