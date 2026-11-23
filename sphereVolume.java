import javax.swing.JOptionPane;

public class sphereVolume {
    static double radius;
    
    sphereVolume(double r){
        radius=r;
        
    }
    static double ComputeVolume(){
        return (4/3)*3.14*radius*radius*radius;
    }
    public static void main(String[] args){
        String R=JOptionPane.showInputDialog("Enter radius: ");
        int r=Integer.parseInt(R);
        sphereVolume Volume=new sphereVolume(r);
        JOptionPane.showMessageDialog(null, "Volume= " + Volume.ComputeVolume());

    }
}
