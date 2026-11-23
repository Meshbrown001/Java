class myArray{
    public static void main(String[] args){

        int[] num= {1,2,3,4,5,6,7,8,9,10};
        for (int x=0;x<10;x++){
            System.out.println(num[x]);
        }
    }

}

class myNumbers{
    static int[] num = new int[100];
    public static void main(String[] args){
        for(int x=0;x<100;x++){
            num[x]=x+1;
            System.out.println(num[x]);
        }
    }
}