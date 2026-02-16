class Node {
    String data;
    Node next;

    Node(String dataa) {
        data = dataa;
        next = null;
    }
}

class Llist {
    Node head;

    void add(String value) {
        Node n = new Node(value);

        if (head == null) {
            head = n;
        } else {
            Node h = head;
            while (h.next != null) {
                h = h.next;
            }
            h.next = n;
        }
    }

    Llist split() {
        Llist second = new Llist();

        int count = 0;
        Node h = head;
        while (h != null) {
            count++;
            h = h.next;
        }

        int half = count / 2;

        Node prev = null;
        h = head;

        for (int i = 0; i < half; i++) {
            prev = h;
            h = h.next;
        }

        second.head = h;
        if (prev != null) {
            prev.next = null;
        }

        return second;
    }

    void merge(Llist other) {
        if (head == null) {
            head = other.head;
            return;
        }

        Node h = head;
        while (h.next != null) {
            h = h.next;
        }

        h.next = other.head;
        other.head = null; // empty second list after merge
    }

    void traverse() {
        Node h = head;

        while (h != null) {
            System.out.print(h.data);
            if (h.next != null) {
                System.out.print(" -> ");
            }
            h = h.next;
        }
        System.out.println();
    }
}

class Driver {
    public static void main(String[] args) throws java.io.IOException {

        String file = "input.txt";
        Llist first = new Llist();

        java.util.Scanner input =
                new java.util.Scanner(new java.io.File(file));

        while (input.hasNext()) {
            first.add(input.next());
        }

        input.close();

        Llist second = first.split();

        System.out.println("After Split:");
        System.out.print("myList1: ");
        first.traverse();
        System.out.print("myList2: ");
        second.traverse();

        first.merge(second);

        System.out.println("\nAfter Merge:");
        System.out.print("Merged List: ");
        first.traverse();
        System.out.print("myList2: ");
        second.traverse();
    }
}