package src.escola;

import java.time.LocalDate;
import java.util.*;

public class Escola {
    public List<Professor> Professores = new ArrayList<>();
    public List<Turma> Turmas = new ArrayList<>();
    public List<Aluno> Alunos = new ArrayList<>();
    public List<Colaborador> Colaboradores = new ArrayList<>();
    public String Nome;
    public String Diretor;

    public Escola(String nome, String diretor) {
        this.Nome = nome;
        this.Diretor = diretor;
    }

    // Métodos
    public boolean Matricular_aluno(Aluno a, Turma t) {
        if (a == null || t == null) return false;
        if (t.alunos.size() >= t.limiteAlunos) {
            System.out.println("Turma cheia: " + t.identificador);
            return false;
        }
        if (!Alunos.contains(a)) Alunos.add(a);
        t.inserir_alunos_na_turma(a);
        System.out.println("Aluno matriculado: " + a.nome + " na turma " + t.identificador);
        return true;
    }

    public boolean Expulsar_aluno(Aluno a) {
        if (a == null) return false;
        // remove das turmas
        for (Turma t : Turmas) {
            t.remover_alunos_na_turma(a);
        }
        boolean removed = Alunos.remove(a);
        if (removed) System.out.println("Aluno expulso: " + a.nome);
        return removed;
    }

    public void orientar_aluno(Aluno a, String orientacao) {
        if (a == null) return;
        // simples registro de orientação (imprime e guarda no histórico)
        a.historico.add("Orientação: " + orientacao);
        System.out.println("Orientação registrada para " + a.nome + ": " + orientacao);
    }

    public void contratar_rofessor(Professor p) {
        if (p == null) return;
        if (!Professores.contains(p)) Professores.add(p);
        System.out.println("Professor contratado: " + p.nome);
    }

    public boolean demitir_rofessor(Professor p) {
        if (p == null) return false;
        // remove de turmas
        for (Turma t : Turmas) {
            t.remover_professores_na_turma(p);
        }
        boolean r = Professores.remove(p);
        if (r) System.out.println("Professor demitido: " + p.nome);
        return r;
    }

    public void suspender_professor(Professor p, int dias) {
        if (p == null) return;
        p.suspensoAté = Optional.of(LocalDate.now().plusDays(dias));
        System.out.println("Professor " + p.nome + " suspenso por " + dias + " dias.");
    }

    public void contratar_colaborador(Colaborador c) {
        if (c == null) return;
        if (!Colaboradores.contains(c)) Colaboradores.add(c);
        System.out.println("Colaborador contratado: " + c.nome);
    }

    public boolean demitir_colaborador(Colaborador c) {
        if (c == null) return false;
        boolean r = Colaboradores.remove(c);
        if (r) System.out.println("Colaborador demitido: " + c.nome);
        return r;
    }

    public void suspender_colaborador(Colaborador c, int dias) {
        if (c == null) return;
        c.suspenso = true;
        System.out.println("Colaborador " + c.nome + " suspenso por " + dias + " dias (flag)." );
    }

    public void definir_escala_do_colaborador(Colaborador c, String escala) {
        if (c == null) return;
        c.escala = escala;
        System.out.println("Escala de " + c.nome + " definida para: " + escala);
    }
}
