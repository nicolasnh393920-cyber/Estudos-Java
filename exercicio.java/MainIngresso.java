public class MainIngresso {
    public static void main(String[] args) {
        Ingresso inteira = new Ingresso(40.0, "Interestelar", false);
        Ingresso meia = new MeiaEntrada(40.0, "Interestelar", false);
        Ingresso familia3 = new IngressoFamilia(40.0, "Interestelar", true, 3);
        Ingresso familia4 = new IngressoFamilia(40.0, "Interestelar", true, 4);

        System.out.println("Filme: " + inteira.getNomeFilme() + " | Dublado: " + inteira.isDublado());
        System.out.println("Ingresso Inteira: R$ " + inteira.getValorReal());
        System.out.println("Meia Entrada: R$ " + meia.getValorReal());
        System.out.println("Família (3 pessoas - sem desconto): R$ " + familia3.getValorReal());
        System.out.println("Família (4 pessoas - com 5% desconto): R$ " + familia4.getValorReal());
    }
}