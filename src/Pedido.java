import java.util.ArrayList;
import java.util.List;

public class Pedido implements PedidoSubject {

    private String id;
    private String status;
    private Cliente cliente;
    private List<PedidoObserver> observadores = new ArrayList<>();

    public Pedido(Cliente cliente, String id, String status) {
        this.cliente = cliente;
        this.id = id;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public void adicionarObserver(PedidoObserver observer) {
        observadores.add(observer);
    }

    @Override
    public void removerObserver(PedidoObserver observer) {
        observadores.remove(observer);
    }

    @Override
    public void notificarObservers() {
        for (PedidoObserver observer : observadores) {
            observer.atualizar(this); // 🔥 CORREÇÃO
        }
    }

    public void atualizarStatus(String novoStatus) {
        if (novoStatus == null || novoStatus.isEmpty()) {
            throw new IllegalArgumentException("Status inválido");
        }
        this.status = novoStatus;
        notificarObservers();
    }
}
