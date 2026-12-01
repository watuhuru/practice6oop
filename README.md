# Практическая работа №6

Работа с коллекциями и файлами на языке Java.

## Часть 1. Коллекции

- **Задание 2:** проверка основных операций со связным списком `LinkedList`.
- **Задание 3:** собственная обобщённая коллекция `MyLinkedList` на основе `LinkedList`.

Запуск из папки `practice-part1`:

```sh
javac -encoding UTF-8 MyLinkedList.java MyLinkedListDemo.java LinkedListDemo.java
java LinkedListDemo
java MyLinkedListDemo
```

## Часть 2. Работа с файлами

Каждое задание выполнено отдельной программой. Все программы работают с файлом `notes.txt` в текущей рабочей папке:

1. `WriteFile.java` — запись введённого текста в файл.
2. `ReadFile.java` — чтение и вывод файла на экран.
3. `ReplaceFile.java` — замена содержимого файла введённым текстом.
4. `AppendFile.java` — добавление введённого текста в конец файла.

Запуск из папки `practice-part2`:

```sh
javac -encoding UTF-8 WriteFile.java ReadFile.java ReplaceFile.java AppendFile.java
java WriteFile
java ReadFile
java ReplaceFile
java AppendFile
```
