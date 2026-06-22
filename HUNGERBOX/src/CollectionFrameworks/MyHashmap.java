package CollectionFrameworks;
import java.util.HashMap;
import java.util.Map;

public class MyHashmap {
    public static void main(String[] args) {
        HashMap<String,Integer>map=new HashMap<>();
        map.put("Akhil",1);
        map.put("abcde",2);
        map.put("bob",3);
        for(String key: map.keySet())
        {
            System.out.println(key+" : "+ map.get(key));

        }
        for(Map.Entry<String,Integer>entry : map.entrySet()){
            System.out.println(entry.getKey()+ ":"+entry.getValue());
        }


    }
}
