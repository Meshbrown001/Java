import javax.swing.JOptionPane;

class sphereArea{
    static int radius;
    sphereArea(int r){
    radius=r;
    }
    static double ComputeArea(){
        return 4*3.14*radius*radius;
    }
    public static void main(String[] args){
        String R= JOptionPane.showInputDialog("Enter the radius: ");
        int r= Integer.parseInt(R);
        sphereArea Area=new sphereArea(r);
        JOptionPane.showMessageDialog(null, "Area= " + Area.ComputeArea());


    }
}