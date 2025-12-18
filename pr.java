import java.util.*;
class cal{
  static int count;
  int pr;
  cal(int pr){
    count=count+1;
    this.pr=pr;
  }
  static void howmanyobjects(){
    System.out.println("Objects Created for this class 'cal' = "+count);
  }
  public void display(){
    System.out.println("Property value = "+pr);
  }
}
public class Main {
    public static void main(String[] args) {
      cal c1=new cal(20);
      cal c2=new cal(30);
      cal c3=new cal(30);
      cal c4=new cal(30);
      cal c5=new cal(30);
      cal c6=new cal(30);
      c1.display();
      cal.howmanyobjects();
  }
}
