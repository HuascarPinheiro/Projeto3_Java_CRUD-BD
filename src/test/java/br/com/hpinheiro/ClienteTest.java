package br.com.hpinheiro;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import br.com.hpinheiro.dao.generic.jdbc.dao.ClienteDAO;
import br.com.hpinheiro.dao.generic.jdbc.dao.IClienteDAO;
import br.com.hpinheiro.domain.Cliente;

public class ClienteTest {

	@Test
	public void crudCliente() throws Exception {
		IClienteDAO dao = new ClienteDAO();
		
		// Cadastrar
		Cliente cliente = new Cliente();
		cliente.setCodigo("01");
		cliente.setNome("Huascar Pinheiro");
		
		Integer qtd = dao.cadastrar(cliente);
		assertTrue(qtd == 1);
		
		// Consultar
		Cliente clienteBD = dao.consultar(cliente.getCodigo());
		assertNotNull(clienteBD);
		assertNotNull(clienteBD.getId());
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());
		
		// Atualizar
        clienteBD.setNome("Huascar Pinheiro (atualizado)");
        Integer qtdUpd = dao.atualizar(clienteBD);
        assertEquals(Integer.valueOf(1), qtdUpd);
        
        // Listar todos
        List<Cliente> todos = dao.buscarTodos();
        assertNotNull(todos);
        assertTrue(todos.stream().anyMatch(c -> "01".equals(c.getCodigo())));

		
		// Excluir
		Integer qtdDel = dao.excluir(clienteBD);
		assertNotNull(qtdDel);
	}
}