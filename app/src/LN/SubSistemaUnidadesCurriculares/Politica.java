package LN.SubSistemaUnidadesCurriculares;

public class Politica {
    private String codPolitica;
    private String nome;
    private String descricao;

    public Politica() {
        this.codPolitica = null;
        this.nome = "Sem política";
        this.descricao = "Sem política";
    }

    public Politica(String codPolitica, String nome, String descricao) {
        this.codPolitica = codPolitica;
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getCodPolitica() {
        return codPolitica;
    }

    public void setCodPolitica(String codPolitica) {
        this.codPolitica = codPolitica;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "---Política---\n" + 
                "Código Política: " + codPolitica + "\n" +
                "Nome: " + nome + "\n" +
                "Descrição: " + descricao + "\n";
    }
}
