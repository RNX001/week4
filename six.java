import java.util.Scanner;
public class six
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the marks");
    int i=sc.nextInt();
    switch(i){
    case 80:  
    System.out.println("your grade is A");
    break;
    case 60:
    System.out.println("your grade is B");
    break;
    case 40:
    System.out.println("your grade is C");
    break;
    case 32:
    System.out.println("your grade is D");
    break;
    case 27:
    System.out.println("YOU HAVE FAILED!!!!");
    break;
    default:
    System.out.println("invalid choice");
}
}
}