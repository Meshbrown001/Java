public class ListIntegers {
   public  static void main (String[]args){


    System.out.println("FOR LOOP");
 forVersion();

  System.out.println("WHILE LOOP");
 whileVersion ();

  System.out.println("DO WHILE LOOP");
 doWhileVersion();

} 


static void forVersion(){
  System.out.println("Integers from 1-10 using FOR LOOP");
  for(int i=1;i<=10;i++) {
    System.out.println(i);
  }
}


static void whileVersion(){
  System.out.println("Integers from 1-10 using WHILE LOOP");
  int i=1;
  while(i<=10) {
    System.out.println(i);
    i++;
  }
  }



  static void doWhileVersion(){
System.out.println("Integers from 1-10 using DO WHILE LOOP");
int i=1;

do{
  System.out.println(i);
  i++;
}

while(i<=10);
  
  }
}
