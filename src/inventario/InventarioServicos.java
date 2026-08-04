package inventario;

import model.Servico;

import java.util.ArrayList;
import java.util.List;

public class InventarioServicos {
    private final List<Servico> servicos = new ArrayList<>();

    public void registrar(Servico servico) {
        servicos.add(servico);
    }

    public List<Servico> getServicos() {
        return new ArrayList<>(servicos);
    }

    public double calcularTotalRecebido() {
        double total = 0.0;
        for (Servico servico : servicos) {
            total += servico.getPreco();
        }
        return total;
    }

    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Relatório de Serviços do Dia =====\n");
        for (Servico servico : servicos) {
            sb.append(servico.getDescricao()).append("\n");
        }
        sb.append("=========================================\n");
        sb.append(String.format("Total de serviços realizados: %d%n", servicos.size()));
        sb.append(String.format("Total recebido: R$ %.2f%n", calcularTotalRecebido()));
        return sb.toString();
    }
}