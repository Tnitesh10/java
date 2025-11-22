 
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
//         // System.out.println(a);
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

//SWITCH CASE:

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


// practice session.......

// 

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         double temp= 103.5;
//         if(temp >100){
//             System.out.println("you have fever");
//         }
//         else{
//             System.out.println("you dont have fever");
//         }
//     }
// }
//

// question 3........
  



// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter week number (1-7 :)");
//         int week = sc.nextInt();
//         switch(week){
//             case 1:System.out.println("Monday");
//                      break;
//             case 2:System.out.println("tuesday");
//                      break;
//             case 3:System.out.println("Wednesday");
//                      break;
//             case 4:System.out.println("thursday");
//                     break;
//             case 5:System.out.println("Friday");
//                     break;
//             case 6:System.out.println("Saturday");
//                      break;
//             case 7:System.out.println("Sunday");
//                      break;
//             default:System.out.println("not possible");
            

//           }
//     }
// }

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Input the year :");
//         int year = sc.nextInt();


//         boolean x = (year %4)== 0;
//         boolean y = (year %100)!=0;
//         boolean z = ((year %100 ==0)&& (year %400 ==0));

//         if(x &&(y||z)){
//             System.out.println(year + "is leap year");

//         }
//         else{
//             System.out.println(year + " is not leap year");
//         }
//     }
// }

// LOOP  BASED TOPIC.... 

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int counter = 0;
//         while(counter<100){
//             System.out.println("Hello world");
//             counter++;
//         }
//         System.out.println("printed HW 100x");

//     }
// }

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int counter = 1;
//         while(counter <=10){
//             System.out.print(counter + " ");
//             counter++;
//         }
//     }
// }

//  PRINT NUMBER FROM 1 TO N....


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int counter = 1;
//         while (counter <=n) {
//             System.out.println(counter);
//             counter++;
//         }
//     }
// }



// sum of n natural number

// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum=0;

//         int i = 1;
//         while(i <= n){
//             sum  += i;
//             i++;
//         }
//         System.out.println("sum is : " + sum);

//     }
// }
 
//using for loop/........''''''......




// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         for(int i=1; i<=10; i++){
//             System.out.println("hello World");
        
//         }
//     }
// }


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         // for(int line= 1; line<=4;line++){
//         //     System.out.println("*****");
//         int line=1;
//         while(line <=4){
//             System.out.println("****");
//             line++;

//         }
//         }
//     }
// reverse the number ''''''......


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int n = 10899;
//         while(n >0){
//             int lastdigit= n%10;
//             System.out.print(lastdigit);
//             n =n/10;
//         }
//         System.out.println();
//     }
// }

// Reverse the given number 


// import java.util.*;
// public class JavaBasics{
//     public static void main(String args[]){
//         int n= 10899;
//         int rev =0;
//         while(n >0){
//             int lastdigit = n%10;
//             rev = (rev*10)+lastdigit;
//             n = n/10;
           
//         }
//         System.out.println(rev);
//     }
// }


// do while loop.....////,,,,,,......


import java.util.*;
public class JavaBasics{
    public static void main(String args[]){
        int counter=1;
        do{
            System.out.println("Hello world");
        } while(counter <=10);
    }
}