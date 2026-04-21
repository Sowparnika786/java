 //returning an object//
 class S {
    int a,b;
    S(int i,int u){
        a=i;
        b=u;
    }
    S inc() {
    S obj=new S(a+2,b+3);
    return obj;

    }

    
}
public class H{
    public static void main(String[]args){
        S a1=new S(2,3);
        S a2;
        a2=a1.inc();
        System.out.println(a1.a+a1.b);
        System.out.println(a2.a+a2.b);
    }

}

