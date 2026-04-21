
class H {
    void m1(){
        System.out.println("java");

    }          }
    class B extends H{
        void m2(){
            System.out.println("program");
        }
    }
    class I{
        public static void main(String[]args){
            B b1= new B();
            b1.m1();
            b1.m2();

        }
    }

    

