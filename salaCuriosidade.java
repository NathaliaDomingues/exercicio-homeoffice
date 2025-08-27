public class salaCuriosidade extends Sala {
    public salaCuriosidade() {
        super("Sala das Curiosidades", "Saiba mais sobre o Java", 2025);
    }

    public void exibirInfo() {

        System.out.println("--CURIOSIDADES--");
        System.out.println("- 'Java' vem do café, por causa da popularidade do café entre os desenvolvedores na ilha de java, na indonésia.");
        System.out.println("- A linguagem Java não foi criada para a internet, mas sim com o objetivo de desenvolver software para dispositivos embarcados, como televisores interativos e controles remotos inteligentes.");
        System.out.println("- Java foi a linguagem principal para o desenvolvimento de aplicativos Android por muitos anos, antes da ascensão do Kotlin.");
        System.out.println("- O Java é uma linguagem muito utilizada em softwares corporativos de grande escala, aplicações móveis, aplicações baseadas na nuvem, serviços de backend e jogos.");
    }
}