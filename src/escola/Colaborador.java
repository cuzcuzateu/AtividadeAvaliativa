package src.escola;

public class Colaborador {
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public String cargo;
    public double salario;
    public String escala;
    public boolean suspenso;

    public Colaborador(String nome, String cpf, String cargo) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.escala = "Não definida";
        this.suspenso = false;
    }

    public String verificar_escala_de_trabalho() {
        return escala + (suspenso ? " (suspenso)" : "");
    }

    public void bater_ponto() {
        System.out.println(nome + " bateu ponto em " + java.time.LocalDateTime.now());
    }
}
