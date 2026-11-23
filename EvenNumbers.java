public class EvenNumbers {
    public static void main(){
forVersion();
whileVersion();
doWhileVersion();
    }

    static void forVersion(){
        System.out.println("Even numbers between 1-100 using FOR LOOP");
    for(int i=2;i<100;i=i+2){
        System.out.println(i);
    }
    
    }

    static void whileVersion(){
        System.out.println("Even numbers between 1-100 using WHILE LOOP");
    
    int i=2;
while(i<100) {
System.out.println(i);
i=i+2;
}
}


static void doWhileVersion(){
    System.out.println("Even numbers between 1-100 using DO WHILE LOOP");

     int i=2;
do{
    System.out.println(i);
    i=i+2;
}
while(i<100);
}
}
