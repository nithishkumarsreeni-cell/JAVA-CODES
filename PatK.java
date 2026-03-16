class PatK{
public static void main(String[]args){
int n=10;
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(j==5||(i+j==11&&i<=5)||(i==j&&i>=6)){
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