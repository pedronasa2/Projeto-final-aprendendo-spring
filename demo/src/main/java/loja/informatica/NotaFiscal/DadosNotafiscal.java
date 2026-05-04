package loja.informatica.NotaFiscal;

import jakarta.persistence.*;
import loja.informatica.cliente.Cliente;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record DadosNotafiscal(

        Long id,
        Cliente cliente,
        LocalDateTime data,
        BigDecimal valorTotal,
        List<DadosItem> listaItens
) {
    public DadosNotafiscal(NotaFiscal nota) {
        this(nota.getId(), nota.getCliente(), nota.getData(), nota.getValorTotal(), nota.getListaItens().stream().map(i -> new DadosItem(i)).toList());
    }
}
