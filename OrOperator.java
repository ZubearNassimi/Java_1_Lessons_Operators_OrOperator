package Lessons.Operators;

public class OrOperator {
    public static void main(String[]args){
        int width=5;
        int length=10;

        System.out.println(true||true); // OR operator in math
        System.out.println(true||false);
        System.out.println(false||true);
        System.out.println(false||false);
        System.out.println("(width==0)||(length==0) = " + ((width==0)||(length==0)));
        System.out.println("(width>0)||(length<0) = " + ((width>0)||(length<0)));
        System.out.println("(width>=0)||(length>=0) = " + ((width>=0)||(length>=0)));

    }
}

