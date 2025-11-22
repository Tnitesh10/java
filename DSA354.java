import java.util.*;
public class DSA354 {
    public static void main(String agrs[]){
        //crate
        HashMap<String,Integer>hm=new HashMap<>();
        hm.put("India",100);
        hm.put("nepal",120);
        hm.put("China",150);
        hm.put("Indonesia",200);
        hm.put("US",60);

        //Iterate
        Set<String>keys=hm.keySet();
        System.out.println(keys);

        for(String k:keys){
            System.out.println("key="+k+ ",value="+hm.get(k));
        }
    }
    
}
