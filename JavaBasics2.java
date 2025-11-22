// // import java.util.*;
// // public class JavaBasics2{
// //     public static void main(String args[]){
// //         for(int i=1 ; i <=5; i++){
// //             if(i==3){
// //                 break;
// //             }
// //             System.out.println(i);
// //         }
// //         System.out.println("i am out of the loop");
// //     }
    

// // }
 


// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         do{
//             System.out.println("Enter your number");
//             int n = sc.nextInt();
//             if(n % 10 ==0){
//                 break;
//             }
//             System.out.println(n);
//         }while(true);
//     }

// }


//using continue statement....

// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         for(int i =1; i <=5;i++){
//             if(i == 3){
//                 continue;
//             }
//             System.out.println(i);
//         }
//     }
// }

// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         do{
//             System.out.println("Enter your number");
//             int n = sc.nextInt();
//             if(n % 10== 0 ){
//                 continue;
//             }
//             System.out.println(n);
//         }while(true);
    
//     }
// }


//CHECK THE NUMBER ARE  PRIME OR NOT......

// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         if(n == 2){
//             System.out.println("n is prime");
//         }else{
//             boolean isPrime = true;
//             for(int i=2;i<= Math.sqrt(n); i++);{
//                 if(n %i == 0){
//                 isPrime =false;
//                 }
//             }
//             if(isPrime== true){
//                 System.out.println("n is prime");
//             }
//             else{
//                 System.out.println("n is not prime");
//             }
            
//         }
//     }
// }



// PRACTICE QUESTION 2......


// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int number;
//         int choice;
//         int evenSum=0;
//         int oddSum=0;
//         do{
//             System.out.println("enter  number");
//             number = sc.nextInt();
//             if(number%2==0){
//                 evenSum += number;
//             }
//             else{
//                 oddSum += number;
//             }
//             System.out.print("Do you want to continue? Press 1 for yes or 0 for no");
            
//             choice = sc.nextInt();

//         }while(choice==1);

//         System.out.println("Sum of even numbers: " +evenSum);
//         System.out.println("Sum of odd numbers: " +oddSum);
//     }

// }
// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int num ;
//         int fact = 1;
//         System.out.println("Enter any positive integer: ");
//         num = sc.nextInt();
//         for(int i=1; i<= num;i++){
//             fact *= i;
//         }
//         System.out.println("Factorial: "  +fact);
//     }
// }


//      pratice question 4.......



// Pattern  print

// import java.util.*;
// public class JavaBasics2{
//     public static void main(String args[]){
//         int n =4;
//         for(int line =1;line <=4;line++){
//             for(int star =1;star<= 4-line+1; star++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

 //PRINT HALF PYRAMID

//  import java.util.*;
//  public class JavaBasics2{
//     public static void main(String args[]){
//         int n = 4;
//         for(int line=1;line<=n;line++){
//             for(int number=1;number<=line;number++){
//                 System.out.print(number);
//             }
//             System.out.println();
//         }
//     }
//  }


//  PRINT CHARACTER PATTERN

import java.util.*;
public class JavaBasics2{
    public static void main(String args[]){
        int n=8;
        char ch='A';
        for(int line=1;line<=n;line++){
            for(int chars=1;chars<=line;chars++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}