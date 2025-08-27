public class Visitante{
    String nome;
    int idade;

    public Visitante(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void explorarSala(Sala sala) {
        System.out.println(nome + ", você está na " + Sala.getNome());
        System.out.println("Descrição: " + Sala.getDescricao());
        System.out.println("Ano de criação: " + Sala.getAnoCriacao() + "\n");

        sala.exibirInfo();
        }
    }