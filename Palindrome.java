import java.util.Scanner;
class Palindrome{
public static void main(String [] args){
Scanner sc= new Scanner(System.in);
int a = sc.nextInt();
int org=a;
int b=0;
while(a>0){
int i=a%10;
b=b*10+i;
a=a/10;
}
if(org==b)
System.out.println("The given number is palindrome");
else
System.out.println("The given number is not a Palindrome");
}
}