import java.util.Scanner;
class AddDigits{
public static void main(String []args){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int sum=0;
while(num>0){
int digit=num%10;
sum+=digit;
num/=10;
}
System.out.println("The sum of the odd digits in the number is "+sum);
}
}
