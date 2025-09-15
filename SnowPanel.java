import java.awt.*;
import javax.swing.*;
//YOU MUST ADD THE CORRECT TIMER:
import javax.swing.Timer;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.*;

//must 'extend' JPanel 
//You can rename the class to anything you wish - default is 'PanelTemplate'
public class SnowPanel extends JPanel
{
  //variables for the overall width and height
  private int w, h;
  //one snowflake
  private Flake firstSnow;
  private Timer snowTime;
  private Random rng;
  //many snowflakes
  private ArrayList<Flake> snowStorm;

  //sets up the initial panel for drawing with proper size
  public SnowPanel(int w, int h)
  {
    this.w = w;
    this.h = h;
    this.setPreferredSize(new Dimension(w,h));
    this.setBackground(Color.blue);
    firstSnow=new Flake(new Point(w/2,10));

    //make a lot of snow:
    snowStorm=new ArrayList<Flake>();
    rng=new Random();
    int i=0;
    
    while (i<500)
      {
        snowStorm.add(new Flake(new Point(rng.nextInt(w),rng.nextInt(h))));
        i++;
      }
    
    snowTime=new Timer(10,new SnowListener());
    snowTime.start();
    //create an ActionListener called SnowListener in this class

  }


  //all graphical components go here
  
  //this.setBackground(Color c) for example will change background color
  public void paintComponent(Graphics g)
  {
    //this line sets up the graphics - always needed
    super.paintComponent(g);
    firstSnow.draw(g);

    int i=0;
    while(i<snowStorm.size())
      {
        snowStorm.get(i).draw(g);
        i++;
      }

    //all drawings below here:



  }

  private class SnowListener implements ActionListener
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
      
        firstSnow.updateLocation(w,h);
        
        int i=0;
        while(i<snowStorm.size())
          {
            snowStorm.get(i).updateLocation(w,h);
            i++;
          }
        System.out.println(firstSnow.getLocation());
        repaint();
      }
    }
}
