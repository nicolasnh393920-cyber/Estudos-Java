/*
Exercício 16
HIERARQUIA DE RELÓGIOS DO MUNDO (ABSTRAÇÃO, HERANÇA E POLIMORFISMO)

Considere:
Parte A - Criar uma superclasse abstrata Relogio com hora, minuto e segundo, validando os limites nos setters e retornando o horário formatado em HH:MM:SS.
Parte B - Definir o método abstrato converter(Relogio outroRelogio), obrigando cada implementação a extrair os dados de outro relógio e adaptá-los ao seu formato.
Parte C - Criar as subclasses RelogioBrasileiro (formato 24h: 0 a 23) e RelogioAmericano (formato 12h AM/PM, sem horas de 13 a 24).

LÓGICA APLICADA:
// A superclasse Relogio garante a integridade básica dos dados (minutos e segundos entre 0 e 59) e a formatação padrão.
// O método abstrato converter() permite que qualquer relógio receba outro relógio de forma polimórfica, delegando à subclasse a regra de conversão de fuso/formato.
*/

public abstract class Relogio {

    protected int hora;
    protected int minuto;
    protected int segundo;

    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }

    public void setMinuto(int minuto) {
        this.minuto = (minuto >= 0 && minuto <= 59) ? minuto : this.minuto;
    }

    public void setSegundo(int segundo) {
        this.segundo = (segundo >= 0 && segundo <= 59) ? segundo : this.segundo;
    }

    public void setHora(int hora) {
        this.hora = (hora >= 0 && hora <= 23) ? hora : this.hora;
    }

    //Esse String.format("%02d:%02d:%02d", hora, minuto, segundo) tive que pesquisar kk
    public String getHoraFormatada() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
     
    public abstract void converter(Relogio outroRelogio);
}

class RelogioBrasileiro extends Relogio {
    @Override
    public void converter(Relogio outroRelogio) {
        this.setHora(outroRelogio.getHora());
        this.setMinuto(outroRelogio.getMinuto());
        this.setSegundo(outroRelogio.getSegundo());
    }
}

class RelogioAmericano extends Relogio {
    private String periodo = "AM";

    @Override
    public void setHora(int hora) {
        if (hora >= 0 && hora <= 23) {
            if (hora == 0) {
                this.hora = 12;
                this.periodo = "AM";
            } else if (hora >= 13) {
                this.hora = hora - 12;
                this.periodo = "PM";
            } else if (hora == 12) {
                this.hora = 12;
                this.periodo = "PM";
            } else {
                this.hora = hora;
                this.periodo = "AM";
            }
        }
    }

    @Override
    public String getHoraFormatada() {
        return super.getHoraFormatada() + " " + periodo;
    }

    @Override
    public void converter(Relogio outroRelogio) {
        this.setHora(outroRelogio.getHora());
        this.setMinuto(outroRelogio.getMinuto());
        this.setSegundo(outroRelogio.getSegundo());
    }
}