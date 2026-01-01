public class Point {  //Point is a class having 2 values x,y
    double x;
    double y;
    // provide values of x & y during the initialisation
    Point(double x, double y) {
        this.x = x;
        this.y = y;

    }
    //the above returns a hash value when printed like(P1: Point@1fb3ebeb
    //P2: Point@548c4f57)

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
    // this helps us print the actual object instead of the hash value like:
    //P1: Point{x=2.0, y=3.0}
    //P2: Point{x=4.0, y=5.0}
}
