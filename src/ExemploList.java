import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ExemploList {
    public void main(String[] args) {
        List<String> arrayList = new ArrayList<>();

        arrayList.add("Bruno");
        arrayList.add("Ana");
        arrayList.add("Daniel");
        arrayList.add("Bruno");
        arrayList.add("Carlos");
        arrayList.add("Ana");

        IO.println("ArrayList:");
        IO.println(arrayList);

        IO.println();

        List<String> linkedList = new LinkedList<>();

        linkedList.add("Bruno");
        linkedList.add("Ana");
        linkedList.add("Daniel");
        linkedList.add("Bruno");
        linkedList.add("Carlos");
        linkedList.add("Ana");

        IO.println("LinkedList:");
        IO.println(linkedList);
    }
}
