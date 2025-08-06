import java.util.*;

class MultiThree extends Thread{
    public void run(){
        System.out.println("Multiplication table of 3 : ");
        try{
            for(int i=1;i<=10;i++){
                System.out.println(3*i);
                Thread.sleep(500);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Multiplication table 3 exection cmpltd");

        }
    }
}

class MultiFive extends Thread {
    public void run(){
        System.out.println("Multiplication table of 5 : ");
        try{
            for(int i=1;i<=10;i++){
                System.out.println("              "+5*i);
                Thread.sleep(500);

            }
        }catch(Exception e){
            System.out.println(e.getMessage());

        }finally{
            System.out.println("Multiplication table 5 exection cmpltd");

        }
    }
}

class MultiSeven extends Thread{
    public void run(){
        System.out.println("Multiplication table of 7 : ");
        try{
            for (int i = 1; i <=10; i++) {
                System.out.println("                                "+7*i);
                Thread.sleep(500);

            }
        }catch(Exception e){
            System.out.println(e.getMessage());

        }finally{
            System.out.println("Multiplication table 7 exection cmpltd");
  
        }
    }
}
public class Multiplication {
    public static void main(String[] args) {
        
    MultiThree t1=new MultiThree();
    MultiFive t2=new MultiFive();
    MultiSeven t3=new  MultiSeven();
    t1.start();
    t2.start();
    t3.start();

    }
}
