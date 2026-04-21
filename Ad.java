class A {
    int a;
    int b;
    A(int x,int y)
    {
        a=x;
        b=y;}
        void sum(A A1)
        {
            int sum1=A1.a+A1.b;
            System.out.println("sum of a and b :"+sum1);

        } }
    
    public class Ad{
        public static void main(String[]args)
        {
            A Ak=new A(6,7);
            Ak.sum(Ak);

        }
    }

    

