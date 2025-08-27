public abstract class Sala {
    private static String nome;
    private static String descricao;
    private static int anoCriacao;

    public Sala(String nome, String descricao, int anoCriacao){
        Sala.nome = nome;
        Sala.descricao = descricao;
        Sala.anoCriacao = anoCriacao;
    }


    public void setNome(String nome) {
        Sala.nome = nome;
    }
    public static String getNome() {
        return nome;
    }


    public void setDescricao(String descricao) {
        Sala.descricao = descricao;
    }

    public static String getDescricao() {
        return descricao;
    }


    public void setAnoCriacao(int anoCriacao) {
        Sala.anoCriacao = anoCriacao;
    }

    public static int getAnoCriacao() {
        return anoCriacao;
    }
}