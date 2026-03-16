class AddAll{
public static void main(String []args){
int num=1234567;
int sum=0;
while(num>0){
int i=num%10;
sum=sum+i;
num/=10;
}
System.out.println(sum);
}
}