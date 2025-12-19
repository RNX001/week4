import java.util.Scanner;
public class four4
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number");
    int i=sc.nextInt();
    if(i%3==0 && i%5==0){
    System.out.println("your number is divisible");
    }
    else{
    System.out.println("your number is not divisible");
    }
}
}