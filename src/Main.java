import java.util.Scanner;

// ===== 1) Интерфейс продукта =====
// Общий интерфейс для всех типов документов.
// Каждый документ обязан реализовать метод open().
interface Document {
    void open();
}

// ===== 2) Конкретные продукты =====

// Класс Report (Отчет)
class Report implements Document {
    @Override
    public void open() {
        System.out.println("Открыт документ: Report (Отчет)");
    }
}

// Класс Resume (Резюме)
class Resume implements Document {
    @Override
    public void open() {
        System.out.println("Открыт документ: Resume (Резюме)");
    }
}

// Класс Letter (Письмо)
class Letter implements Document {
    @Override
    public void open() {
        System.out.println("Открыт документ: Letter (Письмо)");
    }
}

// Дополнительный тип документа — Invoice (Счет)
class Invoice implements Document {
    @Override
    public void open() {
        System.out.println("Открыт документ: Invoice (Счет)");
    }
}

// ===== 3) Абстрактный создатель (Creator) =====
// Здесь объявляется фабричный метод createDocument(),
// который будет реализован в подклассах.
abstract class DocumentCreator {

    // Фабричный метод — отвечает за создание объекта
    public abstract Document createDocument();

    // Общая логика работы с документом
    // Сначала создаем документ через фабричный метод,
    // затем вызываем его метод open()
    public void openDocument() {
        Document doc = createDocument();
        doc.open();
    }
}

// ===== 4) Конкретные создатели (Concrete Creators) =====

// Фабрика для создания Report
class ReportCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Report();
    }
}

// Фабрика для создания Resume
class ResumeCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Resume();
    }
}

// Фабрика для создания Letter
class LetterCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Letter();
    }
}

// Фабрика для создания Invoice
class InvoiceCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Invoice();
    }
}

// ===== 5) Тестирование в основном классе =====
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Пользователь выбирает тип документа
        System.out.println("Выберите тип документа: report | resume | letter | invoice");
        System.out.print("Введите тип: ");
        String input = scanner.nextLine().trim().toLowerCase();

        DocumentCreator creator = null;

        // Динамический выбор фабрики на основе ввода пользователя
        switch (input) {
            case "report":
                creator = new ReportCreator();
                break;

            case "resume":
                creator = new ResumeCreator();
                break;

            case "letter":
                creator = new LetterCreator();
                break;

            case "invoice":
                creator = new InvoiceCreator();
                break;

            default:
                System.out.println("Ошибка: неизвестный тип документа.");
                return;
        }

        // Создание и открытие документа через фабричный метод
        creator.openDocument();

        scanner.close();
    }
}
