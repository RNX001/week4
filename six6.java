import java.util.Scanner;
public class six6
{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the cost price");
    float l=sc.nextFloat();
    char i;
    float dis=0,sp;
    System.out.println("Enter the catagory of the item");
    i=sc.next().charAt(0);
    if(i=='A'){
    dis=60;
    }
    else if(i=='B'){
    dis=40;
    }
    else if(i=='C'){
    dis=20;
    }
    else if(i=='D'){
    dis=10;
    }
    else
    {
    System.out.println("YOU HAVE WRONG CATAGORY!!!!");
    }
    dis=dis/100;
    sp=l-(l*dis);
    System.out.println("The selling price is:"+sp);
}
}