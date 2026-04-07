package ahusain.collection.edigest.lists;

public class Test {
    public static void main(String[] args) {
        Node node1 = new Node();
        Node node2 = new Node();
        node1.value = 1;
        node1.next = node2;
        node2.value = 4;
        node2.next = null;
        System.out.println("Node 1: { " + node1.value + ", " + node1.next + " }");
        System.out.println("Node 2: { " + node2.value + ", " + node2.next + " }");
    }
}

class Node  {
    int value;
    Node next;

}
