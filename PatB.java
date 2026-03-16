class PatB{
public static void main(String[]args){
int n=10;
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(j==1||(i==5&&j<=9)||(i==1&&j<=9)||(i==10&&j<=9)||(j==n&&i!=1&&i!=5&&i!=10)){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
}
}
