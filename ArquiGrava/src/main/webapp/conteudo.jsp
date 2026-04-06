<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<title>Cadastro Conteudo</title>
</head>
<body>
<br />
	<div class="conteiner" align="center">
		<h1>Cadastro de Conteúdos</h1>
		<br />
		
		<form action="conteudo" method="post">
			<table>
				<tr>
					<td colspan="3">
						<input type="number" min="1" step="1"
						id="codigo" name="codigo" placeholder="#Codigo"
						value='<c:out value="${conteudo.codigo }"/>'
						class="input-group input-group-lg" >
					</td>
					<td colspan="4">
						<input type="text"
						id="titulo" name="titulo" placeholder="Título conteúdo"
						value='<c:out value="${conteudo.titulo }"/>'
						class="input-group input-group-lg" >
					</td>
					<td colspan="1">
						<input type="submit"
						id="botao" name="botao" value="Buscar"
						class="btn btn-dark">
					</td>
					</tr>
				<tr>
					<td colspan="3">
						<input type="text"
						id="descricao" name="descricao" placeholder="Descricao"
						value='<c:out value="${conteudo.descricao }"/>'
						class="input-group input-group-lg" >
					</td>
				</tr>
				<tr>
					<td>
						<input type="submit"
						id="botao" name="botao" value="Inserir"
						class="btn btn-dark">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Atualizar"
						class="btn btn-dark">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Excluir"
						class="btn btn-dark">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Listar"
						class="btn btn-dark">
					</td>								
				</tr>
			</table>
		</form>
	</div>
	<br />
	<div class="conteiner" align="center">
		<c:if test="${not empty saida }">
			<h2 style="color: blue;"><c:out value="${saida }" /></h2>
		</c:if>
	</div>
	<div class="conteiner" align="center">
		<c:if test="${not empty erro }">
			<h2 style="color: red;"><c:out value="${erro }" /></h2>
		</c:if>
	</div>
		<div class="conteiner" align="center">
		<c:if test="${not empty conteudos }">
			<table class="table table-dark table-striped">
				<thead>
					<tr>
						<th>Codigo</th>
						<th>Titulo</th>
						<th>Descricao</th>
						<th></th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="c" items="${conteudos }">
						<tr>
							<td>${c.codigo }</td>
							<td>${c.titulo }</td>
							<td>${c.descricao }</td>
							<td><a href="${pageContext.request.contextPath }/conteudo?acao=editar&codigo=${c.codigo }">EDITAR</a></td>
							<td><a href="${pageContext.request.contextPath }/conteudo?acao=excluir&codigo=${c.codigo }">EXCLUIR</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>
	</div>
</body>
</html>