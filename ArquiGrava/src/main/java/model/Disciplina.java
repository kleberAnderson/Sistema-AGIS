package model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Disciplina {
	private int codigo;
	private String nome;
	private int horasSemanais;
	private int qtdeAulas;
	private List<Curso> cursos;
	private List<Conteudo> conteudos;
	

}
