package persistence;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Conteudo;

public class ConteudoDao implements  ICrud<Conteudo>{
	private GenericDao gDao;

	public ConteudoDao(GenericDao gDao) {
		this.gDao = gDao;
	}
	
	@Override
	public Conteudo buscar(Conteudo conteudo) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "SELECT codigo, titulo, descricao FROM conteudo WHERE codigo = ?";
		PreparedStatement ps = c.prepareStatement(sql);
		ps.setInt(1, conteudo.getCodigo());
		ResultSet rs = ps.executeQuery();
		if(rs.next()) {
			conteudo.setCodigo(rs.getInt("codigo"));
			conteudo.setTitulo(rs.getString("titulo"));
			conteudo.setDescricao(rs.getString("descricao"));
		}
		rs.close();
		ps.close();
		c.close();
		return conteudo;
	}

	@Override
	public List<Conteudo> listar() throws SQLException, ClassNotFoundException {
		List<Conteudo> conteudos = new ArrayList<>();
		Connection c = gDao.getConnection();
		String sql = "SELECT codigo, titulo, descricao FROM conteudo";
		PreparedStatement ps = c.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Conteudo cont = new Conteudo();
			cont.setCodigo(rs.getInt("codigo"));
			cont.setTitulo(rs.getString("titulo"));
			cont.setDescricao(rs.getString("descricao"));
			
			conteudos.add(cont);
		}
		ps.close();
		rs.close();
		c.close();
		return conteudos;
	}

	@Override
	public String inserir(Conteudo conteudo) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_conteudo(?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "I");
		cs.setInt(2, conteudo.getCodigo());
		cs.setString(3, conteudo.getTitulo());
		cs.setString(4, conteudo.getDescricao());
		cs.registerOutParameter(5, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(5);
		
		cs.close();
		c.close();
		
		return saida;
	}

	@Override
	public String atualizar(Conteudo conteudo) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_conteudo(?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1,"U");
		cs.setInt(2, conteudo.getCodigo());
		cs.setString(3, conteudo.getTitulo());
		cs.setString(4, conteudo.getDescricao());
		cs.registerOutParameter(5, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(5);
		
		cs.close();
		c.close();
		
		return saida;
	}

	@Override
	public String excluir(Conteudo conteudo) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_conteudo(?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1,"D");
		cs.setInt(2, conteudo.getCodigo());
		cs.setString(3, conteudo.getTitulo());
		cs.setString(4, conteudo.getDescricao());
		cs.registerOutParameter(5, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(5);
		
		cs.close();
		c.close();
		
		return saida;
	}
}
