public class MyLinkedListDemo {
    public static void main(String[] args) {
        MyLinkedList<String> subjects = new MyLinkedList<>();
        subjects.add("Математика");
        subjects.add("Программирование");
        subjects.add(1, "Физика");
        System.out.println("Список: " + subjects);
        System.out.println("Размер: " + subjects.size());
        System.out.println("Второй элемент: " + subjects.get(1));
        subjects.set(1, "Информатика");
        System.out.println("Содержит программирование: " + subjects.contains("Программирование"));
        subjects.remove(0);
        System.out.println("После изменения и удаления:");
        for (String subject : subjects) {
            System.out.println(subject);
        }
        subjects.clear();
        System.out.println("Список пуст: " + subjects.isEmpty());
    }
}
