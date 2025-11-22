import java.util.*;
public class DSA3513 {
    public static void main(String args[]){
        HashSet<String>cities=new HashSet<>();
        cities.add("delhi");
        cities.add("mumbai");
        cities.add("Bangaluru");
        cities.add("Lucknow");
     //USING ITERATOR:
     
        // Iterator it=cities.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }

         //USING ENHANCED FOR LOOP

         for(String city:cities){
            System.out.println(city);
         }
    }
}
