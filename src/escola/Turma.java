package src.escola;

import java.util.*;

public class Turma {
    public String identificador;
    public List<Professor> professores = new ArrayList<>();
    public List<Aluno> alunos = new ArrayList<>();
    public String horario;
    public String local;
    public int limiteAlunos = 30;

    // presenças: map aluno -> presenças
    public Map<Aluno, Integer> presencas = new HashMap<>();

    public Turma(String id, String horario, String local) {
        this.identificador = id;
        this.horario = horario;
        this.local = local;
    }

    public void definir_limite_de_alunos(int limite) { 
        this.limiteAlunos = limite; 
    }

    public void inserir_na_professores_na_turma(Professor p) {
        if (p == null) return;
        if (!professores.contains(p)) {
            professores.add(p);
            p.turmas.add(this);
        }
    }

    public void inserir_alunos_na_turma(Aluno a) {
        if (a == null) return;
        if (alunos.contains(a)) return;
        if (alunos.size() >= limiteAlunos) {
            System.out.println("Não é possível inserir, limite atingido.");
            return;
        }
        alunos.add(a);
        a.turma = this;
        presencas.putIfAbsent(a, 0);
    }

    public void remover_professores_na_turma(Professor p) {
        if (p == null) return;
        professores.remove(p);
        p.turmas.remove(this);
    }

    public void remover_alunos_na_turma(Aluno a) {
        if (a == null) return;
        alunos.remove(a);
        presencas.remove(a);
        if (a.turma == this) a.turma = null;
    }

    public void registrar_presenca(Aluno a, boolean presente) {
        if (!presencas.containsKey(a)) presencas.put(a, 0);
        if (presente) presencas.put(a, presencas.get(a) + 1);
        // também atualiza os mapas do aluno
        a.frequencias.put(this.identificador, presencas.getOrDefault(a, 0));
        a.totalAulas.put(this.identificador, a.totalAulas.getOrDefault(this.identificador, 0) + 1);
    }
}