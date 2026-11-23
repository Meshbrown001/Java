import javax.swing.JOptionPane;

class Rectangle{
    static int length, width;
    Rectangle(int l, int w){
        length=l;
        width=w;
    }
    static int ComputeArea(){
        return length*width;
    }
    public static void main (String[] args){
        String Leng=JOptionPane.showInputDialog("Enter length: ");
        int length = Integer.parseInt(Leng);
        String Wid= JOptionPane.showInputDialog("Enter width: ");
        int width = Integer.parseInt(Wid);
        Rectangle myRect= new Rectangle(length,width);
        JOptionPane.showMessageDialog(null, "Area= " + myRect.ComputeArea());
    }
}