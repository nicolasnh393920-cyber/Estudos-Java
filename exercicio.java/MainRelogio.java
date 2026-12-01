public class MainRelogio {
    public static void main(String[] args) {
        Relogio br = new RelogioBrasileiro();
        br.setHora(15);
        br.setMinuto(30);
        br.setSegundo(45);

        Relogio us = new RelogioAmericano();
        us.converter(br);

        System.out.println("Brasil: " + br.getHoraFormatada());
        System.out.println("EUA: " + us.getHoraFormatada());
    }
}