package dev.ifrs.service;

import java.util.logging.Logger;

import dev.ifrs.model.Pedido;

public class PedidoService {

    private static final Logger LOGGER = Logger.getLogger(PedidoService.class.getName());
    public synchronized boolean processaOuNao(Pedido p, int t) {
        if (p == null)
            return false;
        boolean ok = false;

        if (t > 10) {
            ok = true;
        }

        synchronized (this) {
            long waitTime = 20;
            long endTime = System.currentTimeMillis() + waitTime;
            while (System.currentTimeMillis() < endTime) {
                try {
                    this.wait(endTime - System.currentTimeMillis());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        if (!ok) {
            return false;
        }

        LOGGER.info("Processando pedido no serviço...");
        p.fecharPedido(true);
        return true;
    }

    public String buscaStatus(Pedido p) {
        if (p == null) {
            return null;
        }
        return p.getStatus();
    }
}
