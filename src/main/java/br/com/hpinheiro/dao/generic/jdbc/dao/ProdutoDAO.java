package br.com.hpinheiro.dao.generic.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import br.com.hpinheiro.dao.generic.jdbc.ConnectionFactory;
import br.com.hpinheiro.domain.Produto;

public class ProdutoDAO implements IProdutoDAO {

    @Override
    public Integer cadastrar(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "INSERT INTO TB_PRODUTO_2 (CODIGO, NOME, VALOR) VALUES (?, ?, ?)";
            stm = connection.prepareStatement(sql);
            stm.setString(1, p.getCodigo());
            stm.setString(2, p.getNome());
            stm.setBigDecimal(3, p.getValor());
            return stm.executeUpdate();
        } finally {
            if (stm != null && !stm.isClosed()) stm.close();
            if (connection != null && !connection.isClosed()) connection.close();
        }
    }

    @Override
    public Produto consultar(String codigo) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "SELECT ID, CODIGO, NOME, VALOR FROM TB_PRODUTO_2 WHERE CODIGO = ?";
            stm = connection.prepareStatement(sql);
            stm.setString(1, codigo);
            rs = stm.executeQuery();

            if (rs.next()) {
                return map(rs);
            }
            return null;
        } finally {
            if (rs != null && !rs.isClosed()) rs.close();
            if (stm != null && !stm.isClosed()) stm.close();
            if (connection != null && !connection.isClosed()) connection.close();
        }
    }

    @Override
    public Integer excluir(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "DELETE FROM TB_PRODUTO_2 WHERE CODIGO = ?";
            stm = connection.prepareStatement(sql);
            stm.setString(1, p.getCodigo());
            return stm.executeUpdate();
        } finally {
            if (stm != null && !stm.isClosed()) stm.close();
            if (connection != null && !connection.isClosed()) connection.close();
        }
    }

    @Override
    public Integer atualizar(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        try {
            connection = ConnectionFactory.getConnection();
            boolean porId = p.getId() != null;

            String sql = porId
                ? "UPDATE TB_PRODUTO_2 SET CODIGO = ?, NOME = ?, VALOR = ? WHERE ID = ?"
                : "UPDATE TB_PRODUTO_2 SET NOME = ?, VALOR = ? WHERE CODIGO = ?";

            stm = connection.prepareStatement(sql);
            if (porId) {
                stm.setString(1, p.getCodigo());
                stm.setString(2, p.getNome());
                stm.setBigDecimal(3, p.getValor());
                stm.setLong(4, p.getId());
            } else {
                stm.setString(1, p.getNome());
                stm.setBigDecimal(2, p.getValor());
                stm.setString(3, p.getCodigo());
            }
            return stm.executeUpdate();
        } finally {
            if (stm != null && !stm.isClosed()) stm.close();
            if (connection != null && !connection.isClosed()) connection.close();
        }
    }

    @Override
    public List<Produto> buscarTodos() throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Produto> lista = new ArrayList<>();
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "SELECT ID, CODIGO, NOME, VALOR FROM TB_PRODUTO_2 ORDER BY ID";
            stm = connection.prepareStatement(sql);
            rs = stm.executeQuery();
            while (rs.next()) {
                lista.add(map(rs));
            }
            return lista;
        } finally {
            if (rs != null && !rs.isClosed()) rs.close();
            if (stm != null && !stm.isClosed()) stm.close();
            if (connection != null && !connection.isClosed()) connection.close();
        }
    }

    private Produto map(ResultSet rs) throws Exception {
        Produto p = new Produto();
        p.setId(rs.getLong("ID"));
        p.setCodigo(rs.getString("CODIGO"));
        p.setNome(rs.getString("NOME"));
        BigDecimal valor = rs.getBigDecimal("VALOR");
        p.setValor(valor);
        return p;
    }
}