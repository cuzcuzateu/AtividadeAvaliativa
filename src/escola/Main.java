package src.escola;

public class Main {
    public static void main(String[] args) {
        // a main NÃO deve ter lógica complexa. Aqui apenas chamamos métodos prontos.
        Escola escola = new Escola("Escola Exemplo", "Dra. Maria");

        Professor prof = new Professor("João Silva", "11122233344");
        prof.salario = 3500.0;

        Aluno aluno = new Aluno("Ana", "99988877766", "2025-0001");

        Turma t1 = new Turma("1A", "08:00-10:00", "Sala 101");
        Disciplina d1 = new Disciplina("Matemática", "08:00-09:00");

        // registrar no sistema
        escola.contratar_rofessor(prof);
        escola.contratar_colaborador(new Colaborador("Carlos", "55544433322", "Secretário"));

        t1.inserir_na_professores_na_turma(prof);
        d1.professores.add(prof);
        d1.turmas.add(t1);

        escola.Turmas.add(t1);
        escola.Matricular_aluno(aluno, t1);

        // ações exemplares: professor registrando presença e notas
        prof.colocar_presenca(aluno, t1, true);
        prof.inserir_notas(aluno, 0, new double[]{8.0, 7.5, 9.0, 4.2});

        // professor define situação acadêmica
        String situ = prof.definir_situacao_academica_do_aluno(aluno);
        System.out.println("Situação de " + aluno.nome + ": " + situ);

        // consultar comprovante (exemplo de chamada simples na main)
        System.out.println(aluno.consultar_comprovante_matricula());

        // gerente de colaboradores define escala
        Colaborador col = escola.Colaboradores.get(0);
        escola.definir_escala_do_colaborador(col, "Segunda a Sexta 08:00-16:00");
        System.out.println(col.verificar_escala_de_trabalho());
    }
}
