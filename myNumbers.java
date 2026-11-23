class myNumbers{
    static int[] num = new int[100];
    public static void main(String[] args){
        for(int x=0;x<100;x++){
            num[x]=x+1;
            System.out.println(num[x]);
        }
    }
}