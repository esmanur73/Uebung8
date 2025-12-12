package h2;

public class H2_main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.print("Liste nach append: ");
        myList.printList();

        myList.insertAfter(45, 4);
        System.out.print("Nach insertAfter(45,4): ");
        myList.printList();

        Node found45 = myList.findFirst(45);
        System.out.println("Erstes 45 gefunden: " + (found45 != null ? found45.value : "null"));

        myList.delete(45);
        System.out.print("Nach delete(45): ");
        myList.printList();
    }
}
