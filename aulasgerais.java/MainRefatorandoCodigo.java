import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Aula: Refatorando Código (SOLID e Clean Code em Java)
 *
 * Na aula (feita no IntelliJ com Gradle), o código original do projeto "warehouse"
 * concentrava tudo na classe Main (menu, estoque, caixa e regras de negócio).
 *
 * Na refatoração, as responsabilidades foram separadas em camadas (SRP):
 * - model   -> BasicBasket, Box, StockInfo (records que representam os dados)
 * - dao     -> BasicBasketDAO, MoneyDAO (acesso e armazenamento dos dados)
 * - service -> BasicBasketService, MoneyService (regras de negócio)
 * - Main    -> Apenas interação com o usuário (menu e entrada/saída)
 *
 * Porém, eu estou vendo as aulas e escrevo no VS Code por questões de afinidade, portanto, tive de fazer algumas mudanças.
 */
public class MainRefatorandoCodigo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MoneyService moneyService = new MoneyService(new MoneyDAO());
    private static final BasicBasketService basicBasketService = new BasicBasketService(new BasicBasketDAO(), moneyService);

    public static void main(String[] args) {
        System.out.println("Bem vindo ao sistema de armazém");
        System.out.println("Selecione a opção desejada");
        var option = -1;
        while (true) {
            System.out.println("1 - Verificar estoque de cesta básica");
            System.out.println("2 - Verificar caixa");
            System.out.println("3 - Receber Cestas");
            System.out.println("4 - Vender Cestas");
            System.out.println("5 - Remover itens vencidos");
            System.out.println("6 - Sair");
            option = scanner.nextInt();
            switch (option) {
                case 1 -> checkStock();
                case 2 -> checkMoney();
                case 3 -> receiveItems();
                case 4 -> soldItems();
                case 5 -> removeItemsOutOfDate();
                case 6 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }
        }
    }

    private static void receiveItems() {
        System.out.println("Informe o valor da entrega");
        var price = scanner.nextBigDecimal();
        System.out.println("Informe a quantidade de cestas da entrega");
        var amount = scanner.nextLong();
        System.out.println("Informe a data de vencimento (ex: 2026-12-31)");
        var validate = LocalDate.parse(scanner.next());

        var box = new Box(amount, validate, price);
        var added = basicBasketService.receive(box);
        System.out.printf("Foram adicionadas %s cestas ao estoque%n", added.size());
    }

    private static void soldItems() {
        System.out.println("Quantas cestas serão vendidas");
        var amount = scanner.nextInt();
        var total = basicBasketService.sold(amount);
        System.out.printf("O valor da venda é de %s%n", total);
    }

    private static void checkStock() {
        var info = basicBasketService.getInfo();
        System.out.printf("Existem %s cestas em estoque, das quais %s estão fora do prazo de validade%n",
                info.total(), info.outOfDate());
    }

    private static void checkMoney() {
        System.out.printf("O caixa no momento é de %s%n", moneyService.getMoney());
    }

    private static void removeItemsOutOfDate() {
        var outOfDate = basicBasketService.removeOutOfDate();
        var lost = outOfDate.stream()
                .map(BasicBasket::price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.printf("Foram descartadas do estoque %s cestas vencidas, o prejuízo foi de %s%n",
                outOfDate.size(), lost);
    }

    // ==================== MODEL (pacote model) ====================

    record BasicBasket(LocalDate validate, BigDecimal price) {
    }

    record Box(long amount, LocalDate validate, BigDecimal unitPrice) {
    }

    record StockInfo(long total, long outOfDate) {
    }

    // ==================== DAO (pacote dao) ====================

    static class BasicBasketDAO {
        private List<BasicBasket> stock = new ArrayList<>();

        public List<BasicBasket> addBatch(final List<BasicBasket> baskets) {
            stock.addAll(baskets);
            return baskets;
        }

        public List<BasicBasket> remove(final int amount) {
            stock.sort(Comparator.comparing(BasicBasket::price));
            var toSold = new ArrayList<>(stock.subList(0, Math.min(amount, stock.size())));
            stock.subList(0, Math.min(amount, stock.size())).clear();
            return toSold;
        }

        public List<BasicBasket> removeOutOfDate() {
            var outOfDate = stock.stream()
                    .filter(b -> b.validate().isBefore(LocalDate.now()))
                    .toList();
            stock = stock.stream()
                    .filter(b -> !b.validate().isBefore(LocalDate.now()))
                    .collect(Collectors.toList());
            return outOfDate;
        }

        public StockInfo getInfo() {
            long total = stock.size();
            long outOfDate = stock.stream()
                    .filter(b -> b.validate().isBefore(LocalDate.now()))
                    .count();
            return new StockInfo(total, outOfDate);
        }
    }

    static class MoneyDAO {
        private BigDecimal money = BigDecimal.ZERO;

        public BigDecimal add(final BigDecimal value) {
            money = money.add(value);
            return money;
        }

        public BigDecimal dec(final BigDecimal value) {
            money = money.subtract(value);
            return money;
        }

        public BigDecimal getMoney() {
            return money;
        }
    }

    // ==================== SERVICE (pacote service) ====================

    static class MoneyService {
        private final MoneyDAO dao;

        public MoneyService(final MoneyDAO dao) {
            this.dao = dao;
        }

        public BigDecimal add(final BigDecimal value) {
            return dao.add(value);
        }

        public BigDecimal dec(final BigDecimal value) {
            return dao.dec(value);
        }

        public BigDecimal getMoney() {
            return dao.getMoney();
        }
    }

    static class BasicBasketService {
        private final BasicBasketDAO dao;
        private final MoneyService moneyService;

        public BasicBasketService(final BasicBasketDAO dao, final MoneyService moneyService) {
            this.dao = dao;
            this.moneyService = moneyService;
        }

        public List<BasicBasket> receive(final Box box) {
            var unitAmount = box.unitPrice();
            var finalPrice = unitAmount.add(unitAmount.multiply(new BigDecimal("0.20")));
            var baskets = Stream.generate(() -> new BasicBasket(box.validate(), finalPrice))
                    .limit(box.amount())
                    .toList();
            return dao.addBatch(baskets);
        }

        public BigDecimal sold(final int amount) {
            var toSold = dao.remove(amount);
            var total = toSold.stream()
                    .map(BasicBasket::price)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            moneyService.add(total);
            return total;
        }

        public StockInfo getInfo() {
            return dao.getInfo();
        }

        public List<BasicBasket> removeOutOfDate() {
            var outOfDate = dao.removeOutOfDate();
            var total = outOfDate.stream()
                    .map(BasicBasket::price)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            moneyService.dec(total);
            return outOfDate;
        }
    }
}
