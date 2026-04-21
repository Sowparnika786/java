public class R {
    void m1(){
        System.out.println("-------good-------");
    }
}
class E extends in {
    void m2(){
        System.out.println("=====day to ======");
    }
}
class A extends in {
    void m3(){
        System.out.println("++++++everyone+++++++");
    }
}
class in {
    public static void main(){
        A s= new A();
        s.m1();
        s.m2();
        s.m3();
    }
    
}
