package model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Conteudo {
	private int codigo;
	private String titulo;
	private String descricao;
	private List<Disciplina> disciplinas;
}
