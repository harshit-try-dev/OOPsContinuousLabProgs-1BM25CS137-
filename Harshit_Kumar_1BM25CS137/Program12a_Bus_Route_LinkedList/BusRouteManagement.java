import java.util.LinkedList;

public class BusRouteManagement {
    static LinkedList<String> route = new LinkedList<>();

    static void addAtBeginning(String stop) {
        route.addFirst(stop);
        System.out.println(stop + " added at the beginning.");
    }

    static void addAtEnd(String stop) {
        route.addLast(stop);
        System.out.println(stop + " added at the end.");
    }

    static void addAtPosition(int position, String stop) {
        if (position < 1 || position > route.size() + 1) {
            System.out.println("Invalid position.");
            return;
        }
        route.add(position - 1, stop);
        System.out.println(stop + " added at position " + position + ".");
    }

    static void removeByName(String stop) {
        if (route.remove(stop)) {
            System.out.println(stop + " removed.");
        } else {
            System.out.println(stop + " not found.");
        }
    }

    static void removeByPosition(int position) {
        if (position < 1 || position > route.size()) {
            System.out.println("Invalid position.");
            return;
        }
        System.out.println(route.remove(position - 1) + " removed from position " + position + ".");
    }

    static void search(String stop) {
        int index = route.indexOf(stop);
        if (index == -1) {
            System.out.println(stop + " not found.");
        } else {
            System.out.println(stop + " found at position " + (index + 1) + ".");
        }
    }

    static void display() {
        System.out.println("Route: " + String.join(" -> ", route) + "\n");
    }

    public static void main(String[] args) {
        addAtEnd("Jayanagar");
        addAtEnd("Majestic");
        addAtBeginning("Banashankari");
        addAtPosition(3, "Lalbagh");
        display();

        search("Lalbagh");
        search("Hebbal");
        removeByName("Jayanagar");
        removeByPosition(1);
        removeByName("Hebbal");
        display();
    }
}
