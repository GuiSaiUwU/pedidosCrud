package entidades;

import java.time.LocalDateTime;

public class Pedido {
    private static int contadorId = 1;

    private int id;
    private String cliente;
    private String descricao;
    private double valor;
    private StatusPedido status;
    private LocalDateTime dataCriacao;

    public Pedido(String cliente, String descricao, double valor, StatusPedido status) {
        this.setCliente(cliente);
        this.setDescricao(descricao);
        this.setValor(valor);
        this.setStatus(status);

        this.setDataCriacao(LocalDateTime.now());

        this.id = contadorId++;
    }

    // As validações de campos estão no Service
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public static int getContadorId() {
        return contadorId;
    }

    public static void setContadorId(int contadorId) {
        Pedido.contadorId = contadorId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente='" + cliente + '\'' +
                ", descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", status=" + status +
                ", dataCriacao=" + dataCriacao +
                '}';
    }
}
