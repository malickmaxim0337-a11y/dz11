import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // Демонстрация работы методов
        System.out.println("\n\tЗадача №1\n");
        printLeapYearStatus(2024); // високосный
        printLeapYearStatus(2023); // невисокосный
        printLeapYearStatus(1900); // невисокосный
        printLeapYearStatus(2000); // високосный

        System.out.println("\n\tЗадача №2\n");
        printAppRecommendation(0, 2014); // iOS, старше 2015 - облегчённая
        printAppRecommendation(1, 2015); // Android, 2015 - обычная
        printAppRecommendation(0, 2020); // iOS, новее - обычная

        System.out.println("\n\tЗадача №3\n");
        int days = calculateDeliveryDays(95);
        if (days == -1) {
            System.out.println("Доставка свыше 100 км не осуществляется");
        } else {
            System.out.println("Потребуется дней: " + days);
        }

        // проверка
        System.out.println("Доставка на 20 км: " + calculateDeliveryDays(20) + " день");
        System.out.println("Доставка на 60 км: " + calculateDeliveryDays(60) + " дня");
        System.out.println("Доставка на 100 км: " + calculateDeliveryDays(100) + " дня");
        System.out.println("Доставка на 101 км: " + calculateDeliveryDays(101) + " (недоступна)");
    }

        // Задача 1
    /**
     * Проверяет, является ли год високосным, и выводит результат в консоль.
     * @param year проверяемый год
     */
    public static void printLeapYearStatus(int year) {
        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // Задача 2
    /**
     * Рекомендует версию приложения в зависимости от ОС и года выпуска устройства.
     * @param clientOS          0 – iOS, 1 – Android
     * @param clientDeviceYear  год выпуска телефона
     */
    public static void printAppRecommendation(int clientOS, int clientDeviceYear) {
        // Получаем текущий год
        int currentYear = LocalDate.now().getYear(); // или заменить на 2024 для ручного задания
        String osName = (clientOS == 0) ? "iOS" : "Android";

        if (clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для " + osName + " по ссылке");
        } else {
            System.out.println("Установите версию приложения для " + osName + " по ссылке");
        }
    }

    // Задача 3
    /**
     * Рассчитывает количество дней доставки в зависимости от расстояния.
     * @param deliveryDistance расстояние в км
     * @return количество дней (1, 2 или 3), либо -1, если доставка невозможна
     */
    public static int calculateDeliveryDays(int deliveryDistance) {
        if (deliveryDistance <= 20) {
            return 1;
        } else if (deliveryDistance <= 60) {
            return 2;
        } else if (deliveryDistance <= 100) {
            return 3;
        } else {
            return -1; // доставка недоступна
        }
    }
}


