import java.util.AbstractList;
import java.util.LinkedList;

// Собственная коллекция: хранение данных организовано с помощью связанного списка.
public class MyLinkedList<E> extends AbstractList<E> {
    private final LinkedList<E> elements = new LinkedList<>();

    @Override
    public int size() {
        return elements.size();
    }

    @Override
    public E get(int index) {
        return elements.get(index);
    }

    @Override
    public E set(int index, E element) {
        return elements.set(index, element);
    }

    @Override
    public void add(int index, E element) {
        elements.add(index, element);
        modCount++;
    }

    @Override
    public E remove(int index) {
        E removed = elements.remove(index);
        modCount++;
        return removed;
    }
}
