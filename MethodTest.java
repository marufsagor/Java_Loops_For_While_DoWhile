package ClassFour;

public class MethodTest {

    public  void greet(){
        System.out.println("Assalamu alikum");

    }

    public void Div(int a,int b){
        int result=a/b;
        System.out.println("Resault is:"+result);
    }
public int add(int a, int b){
int c=a+b;
  return c;
}

public int minus(){
   int a=20;
   int b=5;
        return a-b;
}
    public static void main(String[] args) {
        System.out.println("main");

        MethodTest kk= new MethodTest();
        System.out.println("Add is :"+kk.add(1,2));;  // as a non void have to show through printLine,as it returns value
        System.out.println("Minus is:"+kk.minus());

             kk.greet(); // as a voice method, can direct call
             kk.Div(100,2);

    }

}
