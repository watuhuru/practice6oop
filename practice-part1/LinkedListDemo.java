import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("Москва");
        cities.add("Казань");
        cities.addLast("Сочи");
        cities.addFirst("Санкт-Петербург");
        cities.add(1, "Тверь");
        System.out.println("Исходный список: " + cities);
        System.out.println("Количество элементов: " + cities.size());
        System.out.println("Второй элемент: " + cities.get(1));
        cities.set(1, "Тула");
        System.out.println("Есть ли Казань: " + cities.contains("Казань"));
        System.out.println("Первый элемент: " + cities.getFirst());
        System.out.println("Последний элемент: " + cities.getLast());
        cities.remove("Казань");
        cities.removeFirst();
        cities.removeLast();
        System.out.println("После изменений:");
        for (String city : cities) {
            System.out.println(city);
        }
    }
}
