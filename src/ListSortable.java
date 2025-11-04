import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ListSortable<E> {
    private List<E> items;

    public ListSortable() {
        this.items = new ArrayList<>();
    }

    public void addItem(E item) {
        items.add(item);
    }

    public void print() {
        Collections.sort(items, new Comparator<E>() {
            @Override
            public int compare(E o1, E o2) {
                // Giả sử E là KLTN, ta sẽ so sánh tên luận văn (thesisName)
                KLTN<?, ?> k1 = (KLTN<?, ?>) o1;
                KLTN<?, ?> k2 = (KLTN<?, ?>) o2;
                return k1.getThesisName().compareTo(k2.getThesisName());
            }
        });

        // In danh sách sau khi sắp xếp
        for (E item : items) {
            System.out.println(item);
        }
    }
}
