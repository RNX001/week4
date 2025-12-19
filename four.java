import java.util.Scanner;
public class four
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the marks");
    double i=sc.nextDouble();
    if(i>=80){
    System.out.println("your grade is A");
    }
    else if(i>=60){
    System.out.println("your grade is B");
    }
    else if(i>=40){
    System.out.println("your grade is C");
    }
    else if(i<40){
    System.out.println("your grade is D");
    }
    else
    {
    System.out.println("YOU HAVE FAILED!!!!");
    }
}
}