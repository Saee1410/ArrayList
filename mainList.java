import java.util.*;

public class mainList {
    public static void main(String args[]){
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        for(int i=1; i< 5; i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
        }
    
        mainList.add(list1);
        mainList.add(list2);
        mainList.add(list3);

        // ArrayList<Integer> list2 = new ArrayList<>();
        // list2.add(4); list2.add(5); list2.add(6);
        // mainList.add(list2);

        // for(int i=0; i<mainList.size(); i++){
        //     ArrayList<Integer> currList = mainList.get(i);

        //     for(int j=0; j<currList.size(); j++){
        //         System.out.println(currList.get(j) + " ");
        //     }
        //     System.out.println();
        // }

        System.out.println(mainList);
    }
}
