# Trabalho Bônus - SOLID


1. Princípios violados no código original

 --> SRP (Single Responsibility Principle)
    Violado porque o CheckoutService fazia diversas tarefas ao mesmo tempo: iniciar pedido, calcular total, aplicar descontos, selecionar método de pagamento, notificar cliente, entre outras.

 --> OCP (Open/Closed Principle)
    Violado porque os métodos de pagamento eram tratados via if/else. Isso obrigava a modificar o código existente ao adicionar novos métodos, em vez de apenas estender o sistema.

 --> ISP (Interface Segregation Principle)
    Violado porque não havia separação de responsabilidades. Repository e Notifier estavam misturados no mesmo serviço, quando deveriam existir interfaces pequenas e específicas para cada caso.

 --> DIP (Dependency Inversion Principle)
    Violado porque o código dependia diretamente de classes concretas (como Database), quando deveria depender de abstrações (interfaces).



2. Repositório do projeto

Link do GIT: https://github.com/geovannakr/TrabalhoBonusSOLID.git

4. Aplicação dos princípios SOLID na refatoração

# Separação de responsabilidades
Agora, cada classe tem sua função específica:

> Pagamento
> Desconto
> Banco de dados
> Notificação por e-mail

# O CheckoutService apenas orquestra as partes, tornando o sistema mais testável, manutenível e extensível.

>>>>>> Strategy para pagamentos
Substituímos os if/else por Strategy, garantindo:

> Extensibilidade.
> Facilidade para adicionar novos métodos de pagamento.
> Conformidade com o OCP.


5. O que mudou com o bônus

> Novos métodos de pagamento
-- Implementados: MealCardPayment e VoucherPayment.
> OCP aplicado ao preço
> Criada a interface DiscountPolicy.
> O PricingService agora utiliza DiscountPolicy, em vez de conter a lógica fixa de desconto.
> Antes: desconto fixo dentro do PricingService.
> Agora: qualquer política de desconto pode ser criada sem alterar a classe principal.


# Container manual
Criado um Container responsável por:

> Instanciar dependências.
> Injetar tudo no CheckoutService.
> Reduzir acoplamento entre as classes.