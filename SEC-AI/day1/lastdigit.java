import java.util.Scanner;

public class lastdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int input1=sc.nextInt();
        int last=Math.abs(input1%10);
        System.out.println(last);
    }
}
