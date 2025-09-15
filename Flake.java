import java.awt.*;
import javax.swing.*;
import java.util.*;

//make a single snowflake

public class Flake
  {
    private Point location;
    private static final int RADIUS = 5;

    public Flake(Point location)
    {
      this.location=location;
    }

    public void draw(Graphics g)
    {
      g.setColor(Color.white);
      g.fillOval(location.x,location.y,RADIUS,RADIUS);
    }

    public void updateLocation(int w, int h)
    {

      //randomize the left/right location
      Random rng=new Random();
      int xMove=rng.nextInt(3)-1;
      
      //straight down:
      if(location.y>h)
      {
        location.setLocation(location.x+xMove,0);
      }
      else
      {
      location.setLocation(location.x+xMove,location.y+1);
      }
    }

    public Point getLocation()
    {
      return location;
    }
    
  }