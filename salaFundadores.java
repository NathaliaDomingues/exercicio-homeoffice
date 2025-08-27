public class salaFundadores extends Sala{
    public salaFundadores() {
        super("Sala dos Fundadores", "Histõria dos criadores do Java.", 2025);
    }

    public void exibirInfo(){
        String fundadores = """
                James Gosling: Programador canadense, conhecido como o pai da linguagem de programação Java.
                Em 1977, James Gosling se formou bacharel em ciência da computação pela Universidade de Calgary, 
                e em 1983 obteve um PhD em ciência da computação pela Universidade Carnegie Mellon.
            
               Sun Microsystems: Uma empresa de tecnologia americana (1982–2010) conhecida por criar a linguagem de programação Java,
               o sistema operacional Solaris, o processador SPARC e contribuir para o Unix, processadores RISC e NFS (Network File System).
               """;
        System.out.println(fundadores);
    }
}