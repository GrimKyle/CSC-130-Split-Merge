class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        next = null;
    }
}

class Llist {
    Node head;

    // Adds to end
    void add(String value) {
        Node n = new Node(value);
        if (head == null) {
            head = n;
            return;
        }
        tail().next = n;
    }

    // Split into equal halves; return the second half
    Llist split() {
        int n = count();
        if (n == 0) return new Llist();
        if (n % 2 != 0) throw new IllegalStateException("Even number of names required.");
        return splitAt(n / 2);
    }

    // Merge other ends of the lists
    void merge(Llist other) {
        if (other == null || other.head == null) return;
        if (head == null) {
            head = other.head;
            other.head = null;
            return;
        }
        tail().next = other.head;
        other.head = null;
    }

    // Display list elements.
    void traverse() {
        if (head == null) {
            System.out.println("(empty)");
            return;
        }
        for (Node c = head; c != null; c = c.next) {
            System.out.print(c.data);
            System.out.print(c.next == null ? "\n" : " -> ");
        }
    }

    // Node counter
    private int count() {
        int n = 0;
        for (Node c = head; c != null; c = c.next) n++;
        return n;
    }

    // Return tailend of node.
    private Node tail() {
        Node c = head;
        while (c.next != null) c = c.next;
        return c;
    }

    // Splitter
    private Llist splitAt(int half) {
        Llist second = new Llist();
        Node prev = null, c = head;
        for (int i = 0; i < half; i++) {
            prev = c;
            c = c.next;
        }
        second.head = c;
        prev.next = null;
        return second;
    }
}

public class Driver {
    public static void main(String[] args) throws java.io.IOException {
        String file = "input.txt"; // in same project folder

        Llist first = new Llist();
        readFile(file, first);

        Llist second = first.split();

        System.out.println("After split:");
        System.out.print("myList1: ");
        first.traverse();
        System.out.print("myList2: ");
        second.traverse();

        first.merge(second);

        System.out.println("\nAfter merge:");
        System.out.print("merged : ");
        first.traverse();
        System.out.print("myList2: ");
        second.traverse(); // empty after merge by design
    }

    // Reaads the namnes
    private static void readFile(String file, Llist list) throws java.io.IOException {
        java.util.Scanner sc = new java.util.Scanner(new java.io.File(file));
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.length() == 0) continue;

            String[] parts = line.split(",");
            for (int i = 0; i < parts.length; i++) {
                String name = parts[i].trim();
                if (name.length() > 0) list.add(name);
            }
        }
        sc.close();
    }
}
