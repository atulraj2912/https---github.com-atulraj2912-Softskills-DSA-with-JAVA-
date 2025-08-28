 class Demo {
    int p,q;
    int a=100;
    void abc(int x,int y){
        if(x<y){
            System.out.println((y+x)*(y-x+1)/2);
        }
        if(x>y){
            System.out.println((y+x)*(x-y+1)/2);
        }
    }
    
}
public class Basics extends Demo{
    int a=10;
    int b;
    void abc(int x, int y){
        System.out.println(x+y);
    }
    public static void main(String[] args){
        Demo obj2=new Demo();
        Basics obj1=new Basics();
        System.out.println(obj1.a);
        System.out.println(obj1.b);
        obj1.abc(10,20);
        
        
        System.out.println(obj2.a);
        System.out.println(obj2.p+" "+obj2.q);
        obj2.abc(2,5);
    }
}