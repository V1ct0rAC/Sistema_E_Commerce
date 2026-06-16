package br.com.logistica;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Pedido> pedidos = Arrays.asList(
                new Pedido(1L, "Ana", 250.0, "PAGO"),
                new Pedido(2L, "Bruno", 120.0, "PENDENTE"),
                new Pedido(3L, "Carlos", 1500.0, "PAGO"),
                new Pedido(4L, "Ana", 450.0, "PAGO"),
                new Pedido(5L, "Diego", 90.0, "CANCELADO"),
                new Pedido(6L, "Marina", 3000.0, "PENDENTE")
        );

        OptionalDouble mediaPedidos= pedidos.stream().filter(p->p.getStatus().equalsIgnoreCase("PAGO")).
                mapToDouble( Pedido::getValorTotal).average();

        System.out.println(mediaPedidos);

        Optional<Pedido>max=  pedidos.stream().max(Comparator.comparingDouble(Pedido::getValorTotal) );
        System.out.println(max);

       List<String> clientesOrdenados =  pedidos.stream().map(Pedido::getCliente)
               .distinct().sorted().toList();
       System.out.println(clientesOrdenados);


       Map<String,List<Pedido>>separandoPorStatus =  pedidos.stream()
               .collect(Collectors.groupingBy(Pedido::getStatus));
       System.out.println(separandoPorStatus);
       // aqui primeiro eu fiz um map pra separar, sendo q a chave é o status do pedido e o valor
        // infprmações do cliente, depois separei os pedidos ordenando por status


        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}
