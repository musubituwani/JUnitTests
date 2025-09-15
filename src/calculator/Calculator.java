
package calculator;


public class Calculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public int add(int a, int b){
        return a+b;
    }

    public int sub(int a, int b){
        return a-b;
    }
    public int multiply(int a, int b){
        return a*b;
    }
    public double devide(int a, int b){
        if(b==0){
            throw new IllegalArgumentException("Zero devisor");
        }
        return (double) a/b;
    }
    public boolean IsEven(int n){
        return n%2 == 0;
    }
    public boolean IsPrime(int n){
        if(n<=1) return false;
        if(n==2) return true;
        if(n%2==0) return false;
        for(int i=3; i<n/2;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}
