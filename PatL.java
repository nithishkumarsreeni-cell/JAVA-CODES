class PatL{
public static void main(String[]args){
int n=10;
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(i==10||(i<=9&&j==1)){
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
