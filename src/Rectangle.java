public class Rectangle {
    double width, height;

    public Rectangle(double width, double height){
        this.height=height;
        this.width=width;
    }
    public Rectangle(){
        height=1;
        width=1;
    }
    double area(){
        return  width*height;
    }
    double perimeter(){
        return (width+height) *2;
    }
}
