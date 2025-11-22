package src.escola;

import java.util.*;

public class Disciplina {
    public String nome;
    public String horario;
    public List<Professor> professores = new ArrayList<>();
    public List<Turma> turmas = new ArrayList<>();
    public List<Aluno> alunos = new ArrayList<>();

    public Disciplina(String nome, String horario) {
        this.nome = nome;
        this.horario = horario;
    }

    public String exibir_grade_de_horario() {
        StringBuilder sb = new StringBuilder();
        sb.append("Disciplina: ").append(nome).append(" => ").append(horario).append("\n");
        
        for (Turma t : turmas) 
            sb.append("Turma: ").append(t.identificador).append(" - ").append(t.horario).append("\n");
        
        return sb.toString();
    }

    public String exibir_professores() {
        StringBuilder sb = new StringBuilder();

        for (Professor p : professores) 
            sb.append(p.nome).append("\n");
        
        return sb.toString();
    }
}