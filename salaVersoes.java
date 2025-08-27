public class salaVersoes extends Sala{
    public salaVersoes(){
        super("Sala das Versões", "Onde você conhecerá as versões do Java", 2025);
    }

    public void exibirInfo(){

        System.out.println("----Versões Importantes----");
        System.out.println("1. Java 1.0 (1996): Primeira versão do Java.");
        System.out.println("2. Java 8 (2014): Foi uma versão importante, pois introduziu as expressões Lambda e a Streams API.");
        System.out.println("3. Java 11 (2018): Versão de Suporte de Longo Prazo da plataforma Java, que introduziu importantes melhorias de desempenho, segurança e novos recursos.");
        System.out.println("4. Java 17 (2021): Versão LTS mais moderna.");
    }
}
