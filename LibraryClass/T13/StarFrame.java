package LibraryClass.T13;

import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;

public class StarFrame extends JFrame {

    public StarFrame(){

        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }  
    
    @Override
    public void paint(Graphics g){
        super.paint(g);

        int cx = 50 ;
        int cy = 100 ;

        int R = 50 ;
        int r = 25 ;

        int[] x = new int[10];
        int[] y = new int[10];

        for(int i = 0 ; i < 10 ; i++ ){
            double angle = Math.toRadians(i * 36 - 60);

            int radious = (i % 2 == 0) ? R : r ;

            x[i] = (int)(cx + radious * Math.cos(angle));
            y[i] = (int)(cy - radious * Math.sin(angle));

        }

        g.setColor(Color.RED);
        g.fillPolygon(x, y, 10);

        g.setColor(Color.BLUE);
        g.drawPolygon(x, y, 10);
        
        g.drawOval(cx - R, cy - R, 2 * R, 2 * R);

    }
    
}
