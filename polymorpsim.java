
import java.util.*;
class Square{
    void Area(int s){
    System.out.println("Area Of Square :"+s*s);
}
}
class Rectangle extends Square {
    void Area(int x,int y){
    System.out.println("Area Of Rectangle :"+ x*y);
}
}
class Triangle extends Square{
    void Area(int b,int h) {
    System.out.println("Area Of Triangle :"+1/2*b*h);
}
}
class Polymorphism{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Side Of Square :");
        int s=sc.nextInt();
        System.out.println("Enter the Length And Breadth Of Rectangle: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println("Enter The Bbase And Height Of Triangle :");
        int b=sc.nextInt();
        int h=sc.nextInt();

    
    Square sq=new Square();
    Rectangle r=new Rectangle();
    Triangle t=new Triangle();
    sq.Area(s);
    r.Area(x,y);
    t.Area(b,h);
    }
}
