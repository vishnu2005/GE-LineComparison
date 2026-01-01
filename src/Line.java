import java.util.Scanner;

public class Line {
    Point p1;
    Point p2;

    Line(Point p1,Point p2){
        this.p1=p1;
        this.p2=p2;
    }

    public Double calculateLength(){
        double l=(Math.sqrt(Math.pow((p2.x-p1.x),2)+Math.pow((p2.y-p1.y),2)));
        System.out.println("Length of line = "+l);
        return l;
    }
}
