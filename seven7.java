import java.util.Scanner;
public class seven7
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the cost price");
    float l=sc.nextFloat();
    char i;
    float dis=0,sp;
    System.out.println("Enter the catagory of the item");
    i=sc.next().charAt(0);
    switch(i){
    case 'A':
        dis=60;
        break;
    case 'B':
        dis=40;
        break;
    case 'C':
        dis=20;
        break;
    case 'D':
        dis=10;
        break;
    default:
        System.out.println("Invalid catagory");
    }
    dis=dis/100;
    sp=l-(l*dis);
    System.out.println("The selling price is:"+sp);
    
}
}