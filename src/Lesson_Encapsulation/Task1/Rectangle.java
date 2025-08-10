package Lesson_Encapsulation.Task1;

public class Rectangle {

    private  int length;
    private  int width;

    public int getLength () {
        return length;
    }

    public  int getWidth () {
        return width;
    }
    public void setLength (int length){
        this.length = length;
    }
    public void setWidth (int width){
        this.width = width;
    }

    public double getRectangle () {
        return length * width ;
    }


}
