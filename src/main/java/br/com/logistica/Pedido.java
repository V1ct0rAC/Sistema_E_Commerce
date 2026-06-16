package br.com.logistica;

public class Pedido {
    private Long id;
    private String cliente;
    private double valorTotal;
    private String status;

    public Pedido(Long id, String cliente, double valorTotal, String status) {
        this.id = id;
        this.cliente = cliente;
        this.valorTotal = valorTotal;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente='" + cliente + '\'' +
                ", valorTotal=" + valorTotal +
                ", status='" + status + '\'' +
                '}';
    }
}
