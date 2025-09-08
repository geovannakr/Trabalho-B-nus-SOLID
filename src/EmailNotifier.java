public class EmailNotifier implements Notifier {
    @Override
    public void notificar(String remetente, String mensagem) {
        System.out.println("Enviando email para " + remetente + ": " + mensagem);
    }
}
