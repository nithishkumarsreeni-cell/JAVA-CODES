import java.util.Scanner;
class OddNumbers{
public static void main(String []args){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
String a=num+" ";
int sum=0;
int i=0;
while(i<a.length()){
int digit=a.charAt(i)-'0';
if(digit%2!=0){
sum=sum*10+digit;
}
i++;
}
System.out.println("The sum of the odd digits in the number is "+sum);
}
}
