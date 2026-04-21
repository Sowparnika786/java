

public class cocat {
    public static void main(String[]args){
     String ta="A";
    ta=ta.concat("B");
    String tb="C";
    ta=ta.concat(tb);
    ta.replace("C","D");
    ta = ta.concat(tb);
    System.out.println(ta);
}
}
//ta=ta.replace("C","D");->this for the assing operator for the o/p:ABDC//
