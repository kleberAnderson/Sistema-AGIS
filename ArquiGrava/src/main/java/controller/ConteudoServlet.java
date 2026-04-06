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
import persistence.ConteudoDao;
import persistence.GenericDao;

@WebServlet("/conteudo")
public class ConteudoServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
    
    public ConteudoServlet() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String acao = request.getParameter("acao");
		String codigo = request.getParameter("codigo");
		
		Conteudo c = new Conteudo();
		String erro = "";
		List<Conteudo> conteudos = new ArrayList<>();
		
		try {
			if (acao != null) {
				c.setCodigo(Integer.parseInt(codigo));
				
				GenericDao gDao = new GenericDao();
				ConteudoDao cDao = new ConteudoDao(gDao);
				
				if (acao.equalsIgnoreCase("excluir")) {
					cDao.excluir(c);
					conteudos = cDao.listar();
					c = null;
				} else {
					c = cDao.buscar(c);
					conteudos = null;
				}
			}
		}catch(SQLException | ClassNotFoundException e) {
			erro = e.getMessage();
		}finally {
			request.setAttribute("erro", erro);
			request.setAttribute("conteudo", c);
			request.setAttribute("conteudos", conteudos);
			RequestDispatcher dispatcher = request.getRequestDispatcher("conteudo.jsp");
			dispatcher.forward(request, response);
		}
		
    }
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		String saida = "";
		String erro = "";
		
		List<Conteudo> conteudos= new ArrayList<Conteudo>();
		Conteudo c = new Conteudo();
		String cmd = "";
		
		try {
			String codigo = request.getParameter("codigo");
			String titulo = request.getParameter("titulo");
			String descricao = request.getParameter("descricao");
			cmd = request.getParameter("botao");
			
			if (!cmd.equalsIgnoreCase("Listar")) {
				c.setCodigo(Integer.parseInt(codigo));
			}
			if (cmd.equalsIgnoreCase("Inserir") || cmd.equalsIgnoreCase("Atualizar")) {
				c.setTitulo(titulo);
				c.setDescricao(descricao);
			}
			
			GenericDao gDao = new GenericDao();
			ConteudoDao cDao = new ConteudoDao(gDao);
			
			if (cmd.equalsIgnoreCase("Inserir")) {
				saida = cDao.inserir(c);
			}
			if (cmd.equalsIgnoreCase("Atualizar")) {
				saida = cDao.atualizar(c);
			}
			if (cmd.equalsIgnoreCase("Excluir")) {
				saida = cDao.excluir(c);
			}
			if (cmd.equalsIgnoreCase("Buscar")) {
				c = cDao.buscar(c);
			}
			if (cmd.equalsIgnoreCase("Listar")) {
				conteudos = cDao.listar();
			}
			
		}catch(SQLException | ClassNotFoundException | NumberFormatException e) {
			saida = "";
			if (erro.contains("input string")) {
				erro = "Preencha os campos corretamente";
			}
		}finally {
			if (!cmd.equalsIgnoreCase("Buscar")) {
				c = null;
			}
			if (!cmd.equalsIgnoreCase("Listar")) {
				conteudos = null;
			}
			request.setAttribute("erro", erro);
			request.setAttribute("saida", saida);
			request.setAttribute("conteudo", c);
			request.setAttribute("conteudos", conteudos);

			RequestDispatcher dispatcher = 
					request.getRequestDispatcher("conteudo.jsp");
			dispatcher.forward(request, response);
		}
	}
	}
