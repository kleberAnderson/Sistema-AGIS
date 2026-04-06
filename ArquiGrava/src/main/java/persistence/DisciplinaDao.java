package persistence;

import java.sql.CallableStatement; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

//import model.Conteudo;
import model.Disciplina;

public class DisciplinaDao implements ICrud<Disciplina> {
	private GenericDao gDao;

	public DisciplinaDao(GenericDao gDao) {
		this.gDao = gDao;
	}

	@Override
	public Disciplina buscar(Disciplina disciplina) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "SELECT codigo, nome, horasSemanais, qtdeAulas FROM disciplina WHERE codigo = ? ";
		PreparedStatement ps = c.prepareStatement(sql);
		ps.setInt(1, disciplina.getCodigo());
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			disciplina.setCodigo(rs.getInt("codigo"));
			disciplina.setNome(rs.getString("nome"));
			disciplina.setHorasSemanais(rs.getInt("horasSemanais"));
			disciplina.setQtdeAulas(rs.getInt("qtdeAulas"));
		}
		rs.close();
		ps.close();
		c.close();
		return disciplina;
	}

	@Override
	public List<Disciplina> listar() throws SQLException, ClassNotFoundException {
		List<Disciplina> disciplinas = new ArrayList<>();
		Connection c = gDao.getConnection();
		String sql = "SELECT codigo, nome, horasSemanais, qtdeAulas FROM disciplina";
		PreparedStatement ps = c.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			Disciplina disciplina = new Disciplina();
			
			disciplina.setCodigo(rs.getInt("codigo"));
			disciplina.setNome(rs.getString("nome"));
			disciplina.setHorasSemanais(rs.getInt("horasSemanais"));
			disciplina.setQtdeAulas(rs.getInt("qtdeAulas"));
			
			disciplinas.add(disciplina);
			
		}
		rs.close();
		ps.close();
		c.close();
		return disciplinas;
	}

	@Override
	public String inserir(Disciplina disciplina) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_disciplina(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1,"I");
		cs.setInt(2, disciplina.getCodigo());
		cs.setString(3,disciplina.getNome());
		cs.setInt(4, disciplina.getHorasSemanais());
		cs.setInt(5,disciplina.getQtdeAulas());
		
		cs.registerOutParameter(6, Types.VARCHAR);
	
		cs.execute();
		String saida = cs.getString(6);
		
		cs.close();
		c.close();
		return saida;
	}

	@Override
	public String atualizar(Disciplina disciplina) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_disciplina(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1,"U");
		cs.setInt(2, disciplina.getCodigo());
		cs.setString(3,disciplina.getNome());
		cs.setInt(4, disciplina.getHorasSemanais());
		cs.setInt(5,disciplina.getQtdeAulas());
		cs.registerOutParameter(6, Types.VARCHAR);
	
		cs.execute();
		String saida = cs.getString(6);
		
		cs.close();
		c.close();
		
		return saida;
	}

	@Override
	public String excluir(Disciplina disciplina) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_disciplina(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1,"U");
		cs.setInt(2, disciplina.getCodigo());
		cs.setString(3,disciplina.getNome());
		cs.setInt(4, disciplina.getHorasSemanais());
		cs.setInt(5,disciplina.getQtdeAulas());
		cs.registerOutParameter(6, Types.VARCHAR);
	
		cs.execute();
		String saida = cs.getString(6);
		
		cs.close();
		c.close();
		return saida;
	}

}
