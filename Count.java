package Practice;
import java.util.Scanner;
public class Count {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter The value of n :");
        int n=scan.nextInt();
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.println("The n Containing : "+count +"  Digits");
    }
}
