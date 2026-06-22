package ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CC {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(5);
        list.add(6);
        list.add(3);
        list.add(12);

//        Comparator<Integer>com=new Comparator<Integer>()
//        {
//            @Override
//            public int compare(Integer a, Integer b)
//            {
//                if(a%10 > b%10)
//                {
//                    return 1;
//                }
//                return -1;
//            }
//        };

        Comparator<Integer> com = (a,b)->a%10 > b%10 ?1 : -1;
        System.out.println(list);
        Collections.sort(list,com);
        System.out.println(list);
    }
}
