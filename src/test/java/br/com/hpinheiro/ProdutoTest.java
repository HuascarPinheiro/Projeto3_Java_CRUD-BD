package br.com.hpinheiro;

import static org.junit.Assert.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.Test;

import br.com.hpinheiro.dao.generic.jdbc.dao.IProdutoDAO;
import br.com.hpinheiro.dao.generic.jdbc.dao.ProdutoDAO;
import br.com.hpinheiro.domain.Produto;

public class ProdutoTest {

    @Test
    public void crudProduto() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto p = new Produto();
        p.setCodigo("PRD01");
        p.setNome("Mouse Gamer");
        p.setValor(new BigDecimal("129.90"));

        // Cadastrar
        assertEquals(Integer.valueOf(1), dao.cadastrar(p));

        // Consultar
        Produto bd = dao.consultar("PRD01");
        assertNotNull(bd);
        assertNotNull(bd.getId());
        assertEquals("Mouse Gamer", bd.getNome());

        // Atualizar (por ID)
        bd.setNome("Mouse Gamer RGB");
        bd.setValor(new BigDecimal("149.90"));
        assertEquals(Integer.valueOf(1), dao.atualizar(bd));

        // Listar
        List<Produto> todos = dao.buscarTodos();
        assertTrue(todos.stream().anyMatch(x -> "PRD01".equals(x.getCodigo())));

        // Excluir
        assertEquals(Integer.valueOf(1), dao.excluir(bd));
    }
}
