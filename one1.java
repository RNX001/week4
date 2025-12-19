import java.util.Scanner;
public class one1
{
public static void main(String[] args){
 Scanner sc=new Scanner(System.in);
    System.out.println("enter the marks");
    double i=sc.nextDouble();
    if(i>=32){
    System.out.println("You have passed");
    }
    else{
    System.out.println("You have failed");
    }
}
}