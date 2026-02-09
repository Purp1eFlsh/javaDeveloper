import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Оператор && (двойной амперсанд) представляет собой логическое «И» (конъюнкцию)
        // Оператор || (две вертикальные черты) — логическое «ИЛИ» (дизъюнкцию).


        System.out.println("Введите пароль");
        Scanner scanner = new Scanner(System.in);
        String login = scanner.nextLine();
        String pass = scanner.nextLine();

        if (login.equalsIgnoreCase("admin")) {
            if (pass.equals("123")) {
                System.out.println("Доступ разрешен");
            } else {
                System.out.println("Отказано в доступе");
            }
        } else {
            System.out.println("Отказано в доступе");
        }
        if (login.equalsIgnoreCase("admin") && pass.equals("123")) {
            System.out.println("Доступ разрешен");
        } else {
            System.out.println("Отказано в доступе");
        }

        while (true) {                                   // Бесконечный цикл
            Scanner scanner1 = new Scanner(System.in);
            System.out.println("Enter command: ");
            String command = scanner1.nextLine();
            if (command.equals("/exit")) {
                break;
            }
        }

        try {
            FileOutputStream out = new FileOutputStream("test.txt" );
            out.write(32);
            out.close();
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        } catch (IOException e) {
            System.out.println("Файл не найден");
        }

    }
}
