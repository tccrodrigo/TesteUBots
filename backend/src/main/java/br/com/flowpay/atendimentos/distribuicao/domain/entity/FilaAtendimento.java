package br.com.flowpay.atendimentos.distribuicao.domain.entity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

/** In-memory representation of a team's attendance queue. */
public class FilaAtendimento {

    private final UUID timeId;
    private final LinkedList<FilaItem> itens = new LinkedList<>();

    public FilaAtendimento(UUID timeId) {
        this.timeId = timeId;
    }

    public void enfileirar(Atendimento atendimento) {
        FilaItem item = new FilaItem(atendimento.getId(), atendimento.getPrioridade().valor(), atendimento.getCreatedAt());
        itens.add(item);
        itens.sort(Comparator.comparingInt(FilaItem::prioridade).reversed()
            .thenComparing(FilaItem::enfileiradoEm));
    }

    public FilaItem proximo() {
        return itens.pollFirst();
    }

    public void remover(UUID atendimentoId) {
        itens.removeIf(i -> i.atendimentoId().equals(atendimentoId));
    }

    public boolean isEmpty() {
        return itens.isEmpty();
    }

    public int tamanho() {
        return itens.size();
    }

    public UUID getTimeId() { return timeId; }
    public List<FilaItem> getItens() { return new ArrayList<>(itens); }

    public record FilaItem(UUID atendimentoId, int prioridade, java.time.LocalDateTime enfileiradoEm) {}
}
