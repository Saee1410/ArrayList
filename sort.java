import java.util.*;

public class sort {
    public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();    
    list.add(1);
    list.add(9);    
    list.add(8);    
    list.add(4);

    System.out.println("Original list: " + list);
    Collections.sort(list);//acceending order
    System.out.println("Sorted list: " + list);

    Collections.sort(list, Collections.reverseOrder());//decending order
    System.out.println("Sorted list in reverse order: " + list);
    }
}
