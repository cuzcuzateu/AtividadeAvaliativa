package src.escola;

import java.util.*;

public class Professor {
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public double salario;
    public List<Disciplina> disciplinas = new ArrayList<>();
    public List<Turma> turmas = new ArrayList<>();
    public List<Aluno> alunos = new ArrayList<>();
    public Optional<java.time.LocalDate> suspensoAté = Optional.empty();

    public Professor(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public List<String> verificar_disciplinas() {
        List<String> out = new ArrayList<>();
        for (Disciplina d : disciplinas) out.add(d.nome);
        return out;
    }

    public void inserir_notas(Aluno a, int disciplinaIndex, double[] notas) {
        if (a == null) return;
        // lógica simples: substituir notas da disciplina pelo índice (se tiver)
        if (disciplinaIndex < 0 || disciplinaIndex >= a.notas.size()) {
            System.out.println("Disciplina inválida para o aluno: " + a.nome);
            return;
        }
        // soma média para posição index (simplificação)
        double media = 0;
        for (double n : notas) media += n;
        media = media / notas.length;
        a.notas.set(disciplinaIndex, media);
        System.out.printf("Notas inseridas para %s (média: %.2f)\n", a.nome, media);
    }

    public void colocar_presenca(Aluno a, Turma t, boolean presente) {
        if (a == null || t == null) return;
        t.registrar_presenca(a, presente);
        System.out.println("Presença registrada: " + a.nome + " -> " + (presente ? "Presente" : "Ausente"));
    }

    public Map<String, String> verificar_cronograma_das_disciplinas() {
        Map<String, String> map = new HashMap<>();
        for (Disciplina d : disciplinas) map.put(d.nome, d.horario);
        return map;
    }

    public boolean verificar_presenca(Aluno a, Turma t, int minPresencas) {
        if (a == null || t == null) return false;
        int total = t.presencas.getOrDefault(a, 0);
        return total >= minPresencas;
    }

    public String definir_situacao_academica_do_aluno(Aluno a) {
        if (a == null) return "Aluno inválido";
        double soma = 0;
        int count = 0;
        for (Double n : a.notas) { if (n != null) { soma += n; count++; } }
        double media = count == 0 ? 0 : soma / count;
        String situacao = media >= 6.0 && a.frequenciaPercentual() >= 75 ? "Aprovado" : "Reprovado";
        a.historico.add("Situação: " + situacao + " (média=" + media + ")");
        return situacao;
    }
}