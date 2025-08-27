public abstract class Sala{
    private static String nome;
    private static String descricao;
    private static int anoCriacao;

    public Sala(String nome, String descricao, int anoCriacao){
        this.nome = nome;
        this.descricao = descricao;
        this.anoCriacao = anoCriacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public static String getNome() {
        return nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public static String getDescricao() {
        return descricao;
    }

    public void setAnoCriacao(int anoCriacao) {
        this.anoCriacao = anoCriacao;
    }

    public static int getAnoCriacao() {
        return anoCriacao;
    }

    public abstract void exibirInfo();
}