import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AppendFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите текст для добавления:");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", true)) {
            writer.write(text);
            System.out.println("Текст записан в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка работы с файлом: " + e.getMessage());
        }
    }
}
