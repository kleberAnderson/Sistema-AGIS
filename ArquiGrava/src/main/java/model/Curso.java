package model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {
	
	private int codigo;
	private String nome;
	private String sigla;
	private int cargaHoraria;
	private int notaEnade;
	private List<Disciplina> disciplinas;
}
