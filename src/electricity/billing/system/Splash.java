package electricity.billing.system;

import javax.swing.*;
import java.awt.*;//it import only classes present in it
import java.awt.geom.*; //java.awt.geom is a separate sub-package and is not included in java.awt.*;.

public class Splash extends JFrame {  //To use JFrame (which is a class for making frames) need to extend the class jFrame
    // constructor of Splash class
    Splash(){
        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/image_converted.jpg"));
        Image image1=imageIcon.getImage().getScaledInstance(350,270,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2=new ImageIcon(image1);
        JLabel imageLabel =new JLabel(imageIcon2);
        add(imageLabel);
        setSize(350,270);//to set frame size
        setLocation(550,300);//set location from where jframe open in desktop
        setUndecorated(true);
        setVisible(true); //by default JFrames are not visible
        setResizable(false);//to make Frame resizable i.e. minimize or maximaze

        /* setShape help us change the shape of the frame.
        Make sure setUndecorated(true) is set before using setShape(), because title bar interfere with it as
        it is controll by os and when we add these setUndecorated title bar get vanish and we can set the frame shape */
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
try{
    Thread.sleep(3000); //pauses the entire thread(process)
}catch(Exception e){
    e.printStackTrace();
}
dispose();// it remove jframe from the memory and free system resourses if that jframe takes
    }

    //main method
    public static void main(String [] arg){

     new Splash(); //constructor called
    }
}
