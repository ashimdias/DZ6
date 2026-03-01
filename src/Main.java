import java.util.*;

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " с помощью банковской карты: " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " через PayPal аккаунт: " + email);
    }
}

class CryptoPayment implements PaymentStrategy {
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " с помощью криптовалюты. Кошелек: " + walletAddress);
    }
}

class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Стратегия оплаты не выбрана");
        } else {
            strategy.pay(amount);
        }
    }
}

interface IObserver {
    void update(String currency, double rate);
}

interface ISubject {
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers(String currency, double rate);
}

class CurrencyExchange implements ISubject {
    private List<IObserver> observers = new ArrayList<>();
    private double rate;

    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String currency, double rate) {
        for (IObserver observer : observers) {
            observer.update(currency, rate);
        }
    }

    public void setRate(String currency, double rate) {
        this.rate = rate;
        System.out.println("Курс " + currency + " изменён на: " + rate);
        notifyObservers(currency, rate);
    }
}

class MobileApp implements IObserver {
    public void update(String currency, double rate) {
        System.out.println("Мобильное приложение: Новый курс " + currency + " = " + rate);
    }
}

class Website implements IObserver {
    public void update(String currency, double rate) {
        System.out.println("Веб-сайт обновлён: " + currency + " теперь стоит " + rate);
    }
}

class AnalyticsSystem implements IObserver {
    public void update(String currency, double rate) {
        if (rate > 500) {
            System.out.println("Аналитика: Высокий курс. Рекомендуем продажу.");
        } else {
            System.out.println("Аналитика: Курс стабилен.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("Введите сумму оплаты:");
        double amount = scanner.nextDouble();

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Банковская карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Введите номер карты:");
                String card = scanner.nextLine();
                context.setStrategy(new CreditCardPayment(card));
                break;
            case 2:
                System.out.println("Введите email PayPal:");
                String email = scanner.nextLine();
                context.setStrategy(new PayPalPayment(email));
                break;
            case 3:
                System.out.println("Введите адрес криптокошелька:");
                String wallet = scanner.nextLine();
                context.setStrategy(new CryptoPayment(wallet));
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        context.executePayment(amount);

        CurrencyExchange exchange = new CurrencyExchange();

        IObserver mobile = new MobileApp();
        IObserver website = new Website();
        IObserver analytics = new AnalyticsSystem();

        exchange.addObserver(mobile);
        exchange.addObserver(website);
        exchange.addObserver(analytics);

        exchange.setRate("USD", 480);
        exchange.setRate("USD", 520);

        exchange.removeObserver(website);

        exchange.setRate("USD", 510);
    }
}