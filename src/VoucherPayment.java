public class VoucherPayment implements PaymentMethod {

    public void pay(double quantidade){
         System.out.println("Pagando via voucher R$" + quantidade);
    }
    

}
