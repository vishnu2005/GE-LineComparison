import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Line Comparison Computation Program");
//
        Main m1=new Main(); //reference of Main class
        Line l1=new Line(m1.getPoint(),m1.getPoint()); //reference of Line object
        l1.calculateLength();
        //UC-2:
        Line  l2=new Line(m1.getPoint(),m1.getPoint());
        m1.isEqual(l1,l2);
        //UC-3:
        m1.compareLengths(l1,l2);
    }
    public Point getPoint(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X coordinate: ");
        double x = sc.nextDouble();
        System.out.print("Enter Y coordinate: ");
        double y = sc.nextDouble();
        Point p1=new Point(x,y);  //constructor-a special method/function used to create object of the class
        return p1;
    }
    //UC-2:
    public Boolean isEqual(Line l1,Line l2){
        Double len1=l1.calculateLength();
        Double len2=l2.calculateLength();
        if(!len1.equals(len2)){
            System.out.println("Lengths do not match");
            return false;
        }
        System.out.println("Lengths match");
        return true;
    }
    //UC-3:
    public void compareLengths(Line l1, Line l2) {
        Double len1 = l1.calculateLength();
        Double len2 = l2.calculateLength();

        int result = len1.compareTo(len2);

        if (result == 0) {
            System.out.println("Both lines are equal");
        }
        else if (result > 0) {
            System.out.println("Line 1 is greater than Line 2");
        }
        else {
            System.out.println("Line 1 is less than Line 2");
        }
    }

}