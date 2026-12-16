import java.util.ArrayList;
import java.util.List;

interface MyIterator<T> {
    boolean hasNext();
    T next();
}

class NameCollection {
    private final List<String> names = new ArrayList<>();

    void add(String name) { names.add(name); }

    MyIterator<String> iterator() {
        return new MyIterator<String>() {
            private int index = 0;

            public boolean hasNext() {
                return index < names.size();
            }

            public String next() {
                return names.get(index++);
            }
        };
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        NameCollection collection = new NameCollection();
        collection.add("Alice");
        collection.add("Bob");

        MyIterator<String> it = collection.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}