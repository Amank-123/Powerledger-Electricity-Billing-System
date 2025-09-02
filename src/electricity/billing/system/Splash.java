package electricity.billing.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {  //To use JFrame (which is a class for making frames) need to extend the class jFrame
    // constructor of Splash class
    Splash(){
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        /*ImageIcon is a class used to  handle images
        parameter passed in its constructor i.e. Classloader.getSystemResource() is class method
        which load image from system local disk*/
        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        /* Image class is used to manipulate image
        to extract it from ImageIcon class use Imageicon method getImage()
        to scale the image use getScalesInstance method under which we can provide height width and
        scaling algorithm used to resize the image while maintaining its quality*/
        Image image1=imageIcon.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);

        ImageIcon imageIcon2=new ImageIcon(image1);// now ImageIcon load image from image1 with the changes we made in image
        JLabel imageLabel =new JLabel(imageIcon2);//used to display image,text,icon,etc
        add(imageLabel);// used to add image,icon,text etc. from JLabel to frame so that it can be visible
        setSize(330,350);//to set frame size
        setLocation(550,300);//set location from where jframe open in desktop
        setUndecorated(true);
        setVisible(true); //by default JFrames are not visible
       // setResizable(false);//to make Frame resizable i.e. minimize or maximize

        /* setShape help us change the shape of the frame.
        Make sure setUndecorated(true) is set before using setShape(), because title bar interfere with it as
        it is control by os and when we add these setUndecorated title bar get vanish, and we can set the frame shape */
      //  setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
try{
    Thread.sleep(80000); //pauses the entire thread(process)
    dispose();// it removes Jframe from the memory and free system resources if that Jframe takes
    new Login();
   // new ModernLoginPage();
}catch(Exception e){
    e.printStackTrace();//print stack of error i.e. show hierarchy from where exception occur
}
    }

    //main method
    public static void main(String [] arg){

     new Splash(); //constructor called
    }
}
