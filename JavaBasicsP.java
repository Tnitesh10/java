
// import java.util.*;
// public class JavaBasics{
//     /**
//      * @param args
//      */
//     public static void main(String args[]){
//         // System.out.println("****");
//         // System.out.println("***");
//         // System.out.println("**");
//         // System.out.println("*");
//         // /out.println(a);
//         // System.out.println(b);
//         // String name ="Tony Stark";
//         // System.out.println(name);
//         // /

//         // // a =b;
//         // // System.out.println(a)
//         Scanner sc = new Scanner(System.in);
//         String input = sc.next();
//         System.out.println(input);

//     }
//  } 
// import  java.util.*;
// public class JavaBasics {
//     public static void main(String args[]) {
//         Scanner sc  = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         //int sum = a+b;
//         int product = a*b;
//         System.out.println(product);
//     }
// }

//area of circle
// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc =  new Scanner(System.in);
//         float rad = sc.nextFloat();
//         float area = 3.14f*rad*rad;
//         System.out.println(area);
//     }
// }

//type conversion
// import java.util.*;
// public class JavaBasics {
//     public static void main (String args[]) {
//         int a = 10;
//         long b = a;
//         System.out.println(b);

//     }
// }
     

// //type casting
// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]) {
//         char  ch = 'a';
//         int number = ch;
//         System.out.println(number);
//     }
// }

// Question 1 varible topic
// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]){
//         Scanner sc = new Scanner (System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int sum = a+b+c ;
//         System.out.println(sum);
//         float average = sum/3;
//         System.out.println(average);

//     }
// }
// question 2 
// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]){
//         Scanner sc = new Scanner (System.in);
//         float side= sc.nextFloat();
//         float area= side*side;
//         System.out.println(area);
//     }
// }   


// operator


// import java.util.*;

// public class JavaBasics{
//     public static void main (String args[]) {
//         int a = 10;
//         int b = 5;
//         System.out.println(a!=b);
        
//     }
// }
// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]){
//         System.out.println(!(3>2) );
//     }
// }        

// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]){
//         int age = 16;
//         if(age >=18){
//             System.out.println("adult: drive,vote");
//         }
//         if(age > 13 &&  age<18){
//             System.out.println("teenager");
//         }
//         else{
//             System.out.println("not adult");
//         }
//     }
// }
//print largest number

// import java.util.*;
// public class JavaBasics{
//     public static void main(String  args[]){
//         int A = 25;
//         int B = 10;
//         if(A >= B){
//             System.out.println("A is the largest of 2");
//         }
//         else{
//             System.out.println("B is the largest of 2");
//         }
//     }
// }

// to check even or odd
// 

//  import java.util.*;
//  public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(n % 2 ==0){
//             System.out.println("Even");
//         }
//         else{
//             System.out.println("Odd");
//         }
//     }
//  }


// to check else if condition
//  import java.util.*;
//  public class JavaBasics{
//     public static void main(String args[]){
//         int age =16;
//         if(age >=18){
//             System.out.println("adult:drive,vote,marriage");
//         }
//         else if(age > 13 && age <18){
//             System.out.println("teenager");
//         }
//         else{
//             System.out.println("child");
//         }
//     }
//  }


// tax calculator

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int Income = sc.nextInt();
//         int tax;
//         if(Income < 500000){
//             tax = 0;
//         }
//         else if(Income <= 500000 && Income<1000000 ){
//             tax = (int) (Income *0.2) ;
//         }
//         else{
//             tax = (int) (Income * 0.3);
//         }
//         System.out.println("your tax is : " + tax);
//     }
// }

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int A = 13 , B = 5, C = 6;
//         if((A>B) && (A>C)){
//             System.out.println("largest is A ");
//         }
//         else if (B>C){
//             System.out.println("largest is B ");
//         }
//         else{
//             System.out.println("largest is C");
//         }
//     }

// }

// ternary operator

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int number = 9;
//         String type = ((number %2) == 0) ? "even" :"odd";
//         System.out.println(type);
//     }
// }


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int marks= 97;
//         String status = marks >= 33 ? "PASS" :"FAIL";
//         System.out.println(status);
//     }
// }


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         char ch = 'a';
//         switch(ch){
//             case 'd': System.out.println("samosa");
//                       break;
//             case 'a': System.out.println("burger");
//                       break;
//             case 'b': System.out.println("pizza");
//                       break;
//             default : System.out.println("we wake up");          
//         }
//     }
// }


// calculator

// import java.util.*;
// public class JavaBasics{
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a : ");
//         int a = sc.nextInt();
//         System.out.println("Enter b : ");
//         int b = sc.nextInt();
//         System.out.println("Enter operator :");
//         char  operator = sc.next().charAt(0);
//         switch(operator){
//             case '+': System.out.println(a+b);
//                      break;
//             case '-':System.out.println(a-b);
//             break;
//             case '*': System.out.println(a*b);
//             case '/': System.out.println(a/b);
//             case '%' : System.out.println(a%b);
//             default : System.out.println("wrong operator");

//         }
//     }
// }



import java.util.*;
public class JavaBasicsP