package day4;
interface Add{
    int sum(int a,int b);
}

public class LambdaExpression {
    public static void main(String[] args) {
        Add obj = (a,b)-> a+b;
        System.out.println("Sum is: "+obj.sum(10,20));
    }
}




/*Lambda Expressions
Writing expressions in a easy and minimal way

 */