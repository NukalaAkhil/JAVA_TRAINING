package CollectionFrameworks;
import java.util.ArrayList;
public class Arrlist {
    public static void main(String[] args){
        ArrayList<String>list=new ArrayList(10);
        list.add("depacito");
        list.add("lost");
        list.add("hope");
        list.add("billie jean");
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }


    }

}
