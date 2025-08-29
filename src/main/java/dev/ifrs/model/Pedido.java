package dev.ifrs.model;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

enum Status {
    NOVO, PROCESSANDO, FECHADO
}

public class Pedido {
    private static final Logger LOGGER = Logger.getLogger(Pedido.class.getName());
    private List<String> itens = new ArrayList<>();
    private double valorTotal;
    private String status = Status.NOVO.name();

    public void adicionarItem(String nome, double preco) {
        if (nome == null || nome.isEmpty()) {
            LOGGER.severe("Item sem nome");
            return;
        }
        itens.add(nome);
        valorTotal += preco;
        if (valorTotal > 1000) {
            LOGGER.warning("Pedido grande!");
        }
    }

    public String resumo() {
        StringBuilder s = new StringBuilder("Pedido: ");
        for (int i = 0; i < itens.size(); i++) {
            s.append(itens.get(i)).append(", ");
        }
        return s.toString();
    }

    public void processar() {
        if (status.equals(Status.NOVO.name())) {
            LOGGER.info("Processando pedido novo...");
            status = Status.PROCESSANDO.name();
        }
        if (status.equals(Status.PROCESSANDO.name())) {
            LOGGER.info("Ainda processando...");
        }

        int tipo = 2;
        switch (tipo) {
            case 1:
                LOGGER.info("Tipo 1");
                break;
            case 2:
                LOGGER.info("Tipo 2");
                break;
            default:
                LOGGER.warning("Tipo desconhecido");
                break;
        }

        try {
            if (valorTotal < 0)
                throw new IllegalStateException("valor negativo?");
        } catch (Exception e) {
            LOGGER.severe(status + " - Erro ao processar pedido: " + e.getMessage());
        }
    }

    public void fecharPedido(boolean notificarCliente) {
        if (!Status.PROCESSANDO.name().equals(status)) {
            LOGGER.warning("Estado inválido");
        }
        status = Status.FECHADO.name();
        if (notificarCliente) {
            LOGGER.info("Notificando cliente...");
        }
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public List<String> getItens() {
        return itens;
    }

    public void setItens(List<String> itens) {
        this.itens = itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
