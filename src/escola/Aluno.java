package src.escola;

import java.util.*;

public class Aluno {
    public String nome;
    public String matricula;
    public String cpf;
    public int idade;
    public String genero;
    public String responsavel;
    public List<Double> notas = new ArrayList<>(Arrays.asList(null, null, null, null));
    public List<Disciplina> disciplinas = new ArrayList<>();
    public Turma turma;

    // histórico e frequências simples
    public List<String> historico = new ArrayList<>();

    public Map<String, Integer> frequencias = new HashMap<>(); // key: disciplina.nome -> presenças
    public Map<String, Integer> totalAulas = new HashMap<>();

    public Aluno(String nome, String cpf, String matricula) {
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
    }

    public List<Double> ver_suas_notas() { return Collections.unmodifiableList(notas); }

    public Map<String, Integer> consultar_frequencias() { return Collections.unmodifiableMap(frequencias); }

    public List<String> consultar_historico() { return Collections.unmodifiableList(historico); }

    public String consultar_comprovante_matricula() {
        return "Comprovante: Aluno=" + nome + ", Matrícula=" + matricula + ", Turma=" + (turma==null?"-":turma.identificador);
    }

    public String consultar_grade_de_horario() {
        StringBuilder sb = new StringBuilder();

        for (Disciplina d : disciplinas) 
            sb.append(d.nome).append(" -> ").append(d.horario).append("\n");

        return sb.toString();
    }

    public int frequenciaPercentual() {
        int presencas = 0, total = 0;
        for (String k : totalAulas.keySet()) {
            total += totalAulas.get(k);
            presencas += frequencias.getOrDefault(k, 0);
        }
        if (total == 0) return 0;
        
        return (int) ((presencas * 100.0) / total);
    }
}
