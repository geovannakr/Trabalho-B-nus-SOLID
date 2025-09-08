public class BaseOrderRepository implements RepositoryOrder {
    @Override
    public void salvar(String ordem, double total) {
        System.out.println("Salvando pedido no banco: " + ordem + " - Total: R$" + total);
    }
}
