package loja.informatica.cliente;

import jakarta.validation.constraints.NotBlank;
import loja.informatica.NotaFiscal.NotaFiscal;

import java.util.List;

public record DadosCastroCliente(

        @NotBlank
        String nome,
        @NotBlank
        String codigo,
        Long id,
        Boolean ativo,
        List<NotaFiscal> nota
        ) {

    public DadosCastroCliente(Cliente cliente) {
        this(cliente.getNome(), cliente.getCodigo(), cliente.getId(), cliente.getAtivo(), cliente.getNotas() );
    }


}
