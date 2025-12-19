import java.util.Scanner;
public class five
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter your age");
    int i=sc.nextInt();
    if(i>=18){
    System.out.println("you are eligible for citizenship");
    }
    else{
    System.out.println("YOU ARE A MINOR");
    }
}
}