package br.com.hpinheiro.dao.generic.jdbc.dao;

import java.util.List;
import br.com.hpinheiro.domain.Produto;

public interface IProdutoDAO {
    Integer cadastrar(Produto p) throws Exception;
    Produto consultar(String codigo) throws Exception;
    Integer excluir(Produto p) throws Exception;
    Integer atualizar(Produto p) throws Exception;
    List<Produto> buscarTodos() throws Exception;
}