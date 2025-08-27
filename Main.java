import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //salas
        salaFundadores sala1 = new salaFundadores();
        salaVersoes sala2 = new salaVersoes();
        salaCuriosidade sala3 = new salaCuriosidade();

        System.out.println("| Museu da Programação |");

        System.out.println("-----Preencha os Campos-----");
        System.out.println("Digite seu nome:\n");
        String nome = scanner.next();
        System.out.println("Digite sua idade:\n");
        int idade = scanner.nextInt();

        String menu = """
                Conheça nossas salas:
                1: Fundadores -> Nesta sala você tem a       |  2: Versões -> Conheça as versões do Java.      |  3: Curiosidades -> Saiba mais sobre essa linguagem.
                oportunidade de conhecer quem criou o Java.  |                                                 |
                                                             |                                                 |
                """;
        System.out.println(menu);

        Visitante visitante = new Visitante(nome, idade);
        System.out.println("Olá " + visitante.nome);
        System.out.println("Digite a sala de sua escolha:");
        String escolha = scanner.next();

        //imprimir
        switch (escolha){
            case "1":
                visitante.explorarSala(sala1);
                sala1.exibirInfo();
                break;
            case "2":
                visitante.explorarSala(sala2);
                sala2.exibirInfo();
                break;
            case "3":
                visitante.explorarSala(sala3);
                sala3.exibirInfo();
                break;
            default:
                System.out.println("Sala Inválida");
            }
        }
    }