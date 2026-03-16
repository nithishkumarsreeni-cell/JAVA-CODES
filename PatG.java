class PatG{
public static void main(String[]args){
int n=10;
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(j==1||i==1||i==10||(j==10&&i>=6)||(i==6&&j>=6)){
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