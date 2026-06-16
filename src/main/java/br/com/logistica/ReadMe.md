Seus Novos Desafios 🚀

Tente resolver estes 4 exercícios utilizando Stream API:

1. Faturamento dos Pedidos Pagos:

Calcule o valor médio (average) dos pedidos que estão com o status "PAGO".

*Dica do Professor: Use mapToDouble para transformar em stream de primitivos e busque por um método que calcule a média. 
Lembre-se que o retorno da média em Java Streams pode ser um OptionalDouble (use .orElse(0.0) para garantir um valor padrão caso a lista esteja vazia).

2. O Maior Pedido (Mapeamento e Comparação):

Encontre o pedido de maior valor da lista inteira, independentemente do status.

*Dica do Professor: Explore o método terminal .max(). Ele recebe um Comparator, por exemplo: Comparator.comparingDouble(Pedido::getValorTotal). 
O retorno será um Optional<Pedido>.

3. Lista de Clientes Únicos e Ordenados:

Gere uma lista contendo apenas os nomes dos clientes que fizeram pedidos, mas atenção: a lista não pode ter nomes repetidos e 
deve estar em ordem alfabética.

*Dica do Professor: Você vai precisar juntar operações intermediárias de filtragem de duplicatas e ordenação antes de coletar o resultado.

4. Agrupamento por Status (Desafio Avançado):
Agrupe os pedidos pelo seu status. O resultado final deve ser um Map<String, List<Pedido>>,onde a chave é o status (ex: "PAGO") 
e o valor é a lista de pedidos que pertencem a esse status.

*Dica do Professor: Use a operação terminal .collect() combinada com Collectors.groupingBy(Pedido::getStatus).