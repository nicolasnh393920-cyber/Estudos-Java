import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainDatasThreads {
    public static void main(String[] args) {
        LocalDate hoje = LocalDate.now();
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Data: " + hoje + " | Formatada: " + agora.format(fmt));

        Runnable tarefa = () -> System.out.println("Executando em paralelo na Thread: " + Thread.currentThread().getName());
        new Thread(tarefa).start();
    }
}