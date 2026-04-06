package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Conteudo;
import model.Disciplina;
import persistence.ConteudoDao;
import persistence.DisciplinaDao;
import persistence.GenericDao;

@WebServlet("/disciplina")
public class DisciplinaServlet extends HttpServlet{
private static final long serialVersionUID = 1L;
	
    public DisciplinaServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String acao = request.getParameter("acao");
		String codigo = request.getParameter("codigo");
		
		
		Disciplina d = new Disciplina();
		String erro = "";
		
		List<Disciplina> disciplinas = new ArrayList<>();
		List<Conteudo> conteudos = new ArrayList<>();
		
		try {
			if (acao != null) {
				d.setCodigo(Integer.parseInt(codigo));
				
				GenericDao gDao = new GenericDao();
				
				DisciplinaDao dDao = new DisciplinaDao(gDao);
				ConteudoDao contDao = new ConteudoDao(gDao);
				conteudos = contDao.listar();
				
				if(acao.equalsIgnoreCase("excluir")) {
					dDao.excluir(d);
					disciplinas = dDao.listar();
					d = null;
				}else {
					d = dDao.buscar(d);
					disciplinas = null;
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			erro = e.getMessage();
		} finally {
			request.setAttribute("erro", erro);
			request.setAttribute("disciplina", d);
			request.setAttribute("disciplinas", disciplinas);
			request.setAttribute("conteudos", conteudos);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("disciplina.jsp");
			dispatcher.forward(request, response);		
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String saida = "";
		String erro = "";
		
		List<Disciplina> disciplinas = new ArrayList<Disciplina>();
		List<Conteudo> conteudos = new ArrayList<Conteudo>();
		Disciplina d = new Disciplina();
		String cmd = "";
		
		try {
			String codigo = request.getParameter("codigo");
			String nome = request.getParameter("nome");
			String horasSemanais = request.getParameter("horasSemanais");
			String qtdeAulas = request.getParameter("qtdeAulas");
			cmd = request.getParameter("botao");
			
			if (!cmd.equalsIgnoreCase("Listar")) {
				d.setCodigo(Integer.parseInt(codigo));
			}
			if (cmd.equalsIgnoreCase("Inserir") || 
					cmd.equalsIgnoreCase("Atualizar")) {
				d.setNome(nome);
				d.setHorasSemanais(Integer.parseInt(horasSemanais));
				d.setQtdeAulas(Integer.parseInt(qtdeAulas));
			}
			
			GenericDao gDao = new GenericDao();
			DisciplinaDao dDao = new DisciplinaDao(gDao);
			
		
			if (cmd.equalsIgnoreCase("Inserir")) {
				saida = dDao.inserir(d);
			}
			if (cmd.equalsIgnoreCase("Atualizar")) {
				saida = dDao.atualizar(d);
			}
			if (cmd.equalsIgnoreCase("Excluir")) {
				saida = dDao.excluir(d);
			}
			if (cmd.equalsIgnoreCase("Buscar")) {
				d = dDao.buscar(d);
			}
			if (cmd.equalsIgnoreCase("Listar")) {
				disciplinas = dDao.listar();
			}
			
		} catch (Exception e) {
			saida = "";
			erro = e.getMessage();
			if (erro.contains("input string")) {
				erro = "Preencha os campos corretamente";
			}
		} finally {
			if (!cmd.equalsIgnoreCase("Buscar")) {
				d = null;
			}
			if (!cmd.equalsIgnoreCase("Listar")) {
				disciplinas = null;
			}
			request.setAttribute("erro", erro);
			request.setAttribute("saida", saida);
			request.setAttribute("disciplina", d);
			request.setAttribute("disciplinas", disciplinas);
			request.setAttribute("conteudos", conteudos);

			RequestDispatcher dispatcher = 
					request.getRequestDispatcher("disciplina.jsp");
			dispatcher.forward(request, response);
		}
		
	}
}
