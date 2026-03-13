public class Test5 {
    public static void main(String[] args) {
        B5 b = new B5();
        C5 c = new C5();
        A5 a1 = new A5();
        A5 a2 = new B5();       A5 a3 = new C5();       b.abc();
        c.abc();
        c.abc(5);       a1.abc();       a2.abc();        a3.abc();
    }
}
