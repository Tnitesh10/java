import java.util.*;

public class DSA {
    public static void main(String args[]){
        //ClassNAme objectName= new ClassName();
        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<String> list2=new ArrayList<>();
        ArrayList<Boolean>list3=new ArrayList<>();


        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list);
        //Get operation 
        int element =list.get(2);
        System.out.println(element);

        //delete
        list.remove(2);
        System.out.println(list);


        // set
        list.set(2,10);
        System.out.println(list); 

        //contains
        System.out.println(list.contains(1));
        System.out.println(list.contains(11)); 


        //print reverse of an arraylist
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }
        System.out.println(); 

    }


    
}
