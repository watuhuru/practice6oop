import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReplaceFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите новый текст:");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", false)) {
            writer.write(text);
            System.out.println("Текст записан в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка работы с файлом: " + e.getMessage());
        }
    }
}
