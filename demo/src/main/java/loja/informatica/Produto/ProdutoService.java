package loja.informatica.Produto;

import jakarta.transaction.Transactional;
import org.hibernate.boot.internal.Abstract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional
@Service
public class ProdutoService {
    @Autowired
    private RepositoryProduto repository;

    public DadosProduto add(DadosProduto dados){
        if (repository.existsByCodigo(dados.codigo())){
            throw new RuntimeException("Codigo do produto já existe");
        }
        return new DadosProduto(repository.save(new Produto(dados)));

    }

    public DadosProduto buscarPorId(Long id) {

        if (repository.existsById(id)) {
            return new DadosProduto(repository.getReferenceById(id));
        }
        throw new RuntimeException("Não exite produtos com o id " + id );
    }

    public DadosProduto buscarPorCodigo(String codigo) {
        if (repository.existsByCodigo(codigo)) {
            return new DadosProduto(repository.getReferenceByCodigo(codigo));
        }
        throw new RuntimeException("Não exite produto por codigo " + codigo);
    }

    public DadosProduto deletar(Long id) {
        if (repository.existsById(id)) {
            var produto = repository.getReferenceById(id);
            produto.setAtivo(false);
            return new DadosProduto(produto);
        }
        throw new RuntimeException("Não exite produtos com o id " + id );
    }
    @Transactional
    public DadosProduto atualizarProduto(DadosProduto dados, Long id) {

        if (repository.existsById(id)) {
            var produto = repository.getReferenceById(id);
            produto.atualizarInfomacoes(dados);
            return new DadosProduto(produto);
        }
        throw new RuntimeException("Não exite produtos com o id " + id );
    }

    public Page<DadosProduto> paginacao(Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao);
    }
}
