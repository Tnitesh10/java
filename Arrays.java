// import java.util.*;
// public class ArraysCC {
//     public static void update(int marks[]){
//         for(int i=0;i<marks.length;i++){
//             marks[i]=marks[i] +1;
//         }
//     }
        
    
//     public static void main(String args[]){
//         int marks[]={96,97,89};
//         update(marks);

//         for(int i=0;i<marks.length;i++){
//             System.out.print(marks[i]+" ");
//         }
//         System.out.println();
       
//     }

// }

// import java.util.*;
// public class ArraysCC{
//     public static int linearSearch(int numbers[],int key){
//         for(int i=0;i<numbers.length;i++){
//             if(numbers[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }

//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10,12,14,16,15};
//         int key=109;

//         int index = linearSearch(numbers,key);
//         if(index == -1){
//             System.out.println("Not found key");
//         }else{
//             System.out.println("key is at index "+index);
//         }
//     }
// }


// import java.util.*;
// public class ArraysCC{


//     public static int getLargest(int numbers[]){

//          int largest= Integer.MIN_VALUE;

//          for(int i=0;i<numbers.length;i++){
//              if(largest < numbers[i]){
//               largest = numbers[i];
//             }
//         }
//         return largest;
//     }

//       public static void main(String args[]){
//          int numbers[] = {1,6,9,8,74,52};
//          System.out.println("largest value is : "+getLargest(numbers));
//     }
// } 

//BINARY SEARCH

// import java.util.*;
// public class ArraysCC{
//     public static int binarySearch(int numbers[],int key){
//         int start=0, end = numbers.length-1;
//         while(start <= end){
//             int mid = (start+ end)/2;

//             if(numbers[mid]==key){
//                 return mid;
//             }
//             if(numbers[mid]>key){
//                 start= mid+1;
//             }else{
//                 end=mid-1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int numbers[]={4,46,89,74,5,25};
//         int key=89;
//         System.out.println("index for key is: " +binarySearch(numbers ,key));
//     }
// }


//REVERSE AN ARRAY

// import java.util.*;
// public class ArraysCC{
//     public static void reverse(int numbers[]){
//         int first=0, last=numbers.length-1;
//         while(first<last){
//             int temp=numbers[last];
//             numbers[last]=numbers[first];
//             numbers[first]=temp;

//             first++;
//             last--;
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};

//         reverse(numbers);
//         for(int i=0;i<numbers.length; i++){
//             System.out.print(numbers[i]+" ");
//         }
//         System.out.println();
//     }
// }

// import java.util.*;
// public class ArraysCC{
//     public static void printPairs(int numbers[]){
//         for(int i=0;i<numbers.length;i++){
//             int curr=numbers[i];
//             for(int j=i+1;j<numbers.length;j++){
//                 System.out.print("(" +curr +"," +numbers[j] + ")");

//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={4,6,8,10,12};
//         printPairs(numbers);
//     }
// }

import java.util.*;
public class ArraysCC{}