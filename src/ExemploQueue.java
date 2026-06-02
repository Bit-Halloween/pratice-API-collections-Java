import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class ExemploQueue {

    public static void main(String[] args) {

        Queue<String> filaLinked = new LinkedList<>();

        filaLinked.add("Bruno");
        filaLinked.add("Ana");
        filaLinked.add("Daniel");
        filaLinked.add("Bruno");
        filaLinked.add("Carlos");
        filaLinked.add("Ana");

        IO.println("LinkedList Queue:");
        IO.println(filaLinked);

        IO.println("Removido: " + filaLinked.poll());
        IO.println("Removido: " + filaLinked.poll());

        IO.println(filaLinked);

        IO.println("\n--------------------\n");

        Queue<String> filaPriority = new PriorityQueue<>();

        filaPriority.add("Bruno");
        filaPriority.add("Ana");
        filaPriority.add("Daniel");
        filaPriority.add("Bruno");
        filaPriority.add("Carlos");
        filaPriority.add("Ana");

        IO.println("PriorityQueue:");
        IO.println(filaPriority);

        IO.println("Removido: " + filaPriority.poll());
        IO.println("Removido: " + filaPriority.poll());

        IO.println(filaPriority);
    }
}