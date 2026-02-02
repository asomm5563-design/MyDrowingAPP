import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class MyShapes extends JPanel {
    public MyShapes()
    {

        setLayout(new FlowLayout());
        setSize(400,400);
        setVisible(true);
        setBackground(Color.MAGENTA);

    }
    Scanner c = new Scanner(System.in);
    int choice;
    String text,col;
    int x1,y1,x2,y2,height,width,stArc,enArc;
    int points;
    int[] xpoint;
    int[] ypoint;
    String hint="";
    public void paintComponent(Graphics g)
    {
        switch(hint)
        {
            case "l":g.drawLine(x1,y1,x2,y2);break;
            case "r":g.drawRect(x1,y1,width,height);break;
            case "c":g.drawOval(x1,y1,width,height);break;
            case "p":g.drawPolygon(xpoint,ypoint,points);
            case "a":g.drawArc(x1,y1,width,height,stArc,enArc);break;
            case "s":g.drawString(text,x1,y1);break;
            case "fr":if(col.equals("red")){g.setColor(Color.RED);g.fillRect(x1,y1,width,height);}
            else if (col.equals("yellow")){g.setColor(Color.YELLOW);g.fillRect(x1,y1,width,height);}
            else if(col.equals("blue")){g.setColor(Color.BLUE);g.fillRect(x1,y1,width,height);}
            break;
            case "o":if(col.equals("red")){g.setColor(Color.RED);g.fillOval(x1,y1,width,height);}
            else if (col.equals("yellow")){g.setColor(Color.YELLOW);g.fillOval(x1,y1,width,height);}
            else if(col.equals("blue")){g.setColor(Color.BLUE);g.fillOval(x1,y1,width,height);}
            //g.fillOval(x1,y1,width,height);break;
        }
        //super.paintComponent(g);
    }
    public void displayOption()
    {
        System.out.println("Please Make a Choice");
        System.out.println("1.Draw Line");
        System.out.println("2.Draw Rectangle");
        System.out.println("3.Draw Circle");
        System.out.println("4.Draw Polygon");
        System.out.println("5.Draw Arc");
        System.out.println("6.Draw String");
        System.out.println("7.Draw Filled Rectangle");
        System.out.println("8.Draw Filled Oval");
        choice = c.nextInt();
        switch(choice)
        {
            case 1:drawMyLine();break;
            case 2:drawMyRectangle();break;
            case 3:drawMyCircle();break;
            case 4:drawMyPolygon();break;
            case 5:drawMyArc();break;
            case 6:drawMyString();break;
            case 7:drawMyFilledRec();break;
            case 8:drawMyFilledOval();break;
            default:
                System.out.println("Not an option");
        }
    }
    public void drawMyLine()
    {
        System.out.println("Please Enter Point 1");
        System.out.println("Please Enter X1");
        x1 = c.nextInt();
        System.out.println("Please Enter Y1");
        y1 = c.nextInt();
        System.out.println("Please Enter Point 2");
        System.out.println("Please Enter X2");
        x2 = c.nextInt();
        System.out.println("Please Enter Y2");
        y2 = c.nextInt();
        hint = "l";
        repaint();
        displayOption();

    }
    public void drawMyRectangle()
    {
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        System.out.println("Please Enter Height");
        height = c.nextInt();
        System.out.println("Please Enter Width");
        width = c.nextInt();
        hint = "r";
        repaint();
        displayOption();
    }
    public void drawMyCircle()
    {
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        System.out.println("Please Enter Height");
        height = c.nextInt();
        System.out.println("Please Enter Width");
        width = c.nextInt();
        hint = "c";
        repaint();
        displayOption();
    }

    public void drawMyPolygon()
    {
        System.out.println("Please Enter the number of points");
        points = c.nextInt();
        xpoint = new int[points];
        ypoint = new int[points];
        System.out.println("Please Enter X points");
        for(int i = 0 ; i < points ; i++)
        {
            System.out.println("Please Enter X point"+(i+1));
            xpoint[i]=c.nextInt();
        }
        System.out.println("Please Enter Y points");
        for(int i = 0 ; i < points ; i++)
        {
            System.out.println("Please Enter Y point"+(i+1));
            ypoint[i]=c.nextInt();
        }
        hint = "p";
        repaint();
        displayOption();
    }

    public void drawMyArc()
    {
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        System.out.println("Please Enter Height");
        height = c.nextInt();
        System.out.println("Please Enter Width");
        width = c.nextInt();
        System.out.println("Please Enter the start Arc");
        stArc = c.nextInt();
        System.out.println("Please Enter the end Arc");
        enArc = c.nextInt();
        hint = "a";
        repaint();
        displayOption();
    }
    public void drawMyString()
    {
        System.out.println("Please Enter the text");
        text = c.next();
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        hint = "s";
        repaint();
        displayOption();
    }

    public void drawMyFilledRec()
    {
        System.out.println("Please choose a color");
        System.out.println("Red");
        System.out.println("Yellow");
        System.out.println("Blue");
        col=c.next();
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        System.out.println("Please Enter Height");
        height = c.nextInt();
        System.out.println("Please Enter Width");
        width = c.nextInt();
        hint = "fr";
        repaint();
        displayOption();
    }
    public void drawMyFilledOval()
    {
        System.out.println("Please choose a color");
        System.out.println("Red");
        System.out.println("Yellow");
        System.out.println("Blue");
        col=c.next();
        System.out.println("Please Enter X");
        x1 = c.nextInt();
        System.out.println("Please Enter Y");
        y1 = c.nextInt();
        System.out.println("Please Enter Height");
        height = c.nextInt();
        System.out.println("Please Enter Width");
        width = c.nextInt();
        hint = "o";
        repaint();
        displayOption();
    }


}
