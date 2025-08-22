package LN.SubSistemaUnidadesCurriculares;

public class Sala {
    private String codSala;
    private String nome;
    private int capacidade;

    public Sala(String codSala, String nome, int capacidade) {
        this.codSala = codSala;
        this.nome = nome;
        this.capacidade = capacidade;
    }

    public String getCodSala() {
        return codSala;
    }

    public void setCodSala(String codSala) {
        this.codSala = codSala;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return "---Sala---\n" + 
                "Código Sala: " + codSala + "\n" +
                "Nome: " + nome + "\n" +
                "Capacidade: " + capacidade + "\n";
    }
}
