public class Test9 {
    public static void main(String args[]){
        Animal9 a = new Animal9();
        Mammal9 m = new Mammal9();
        Animal9 r = new Reptile9();
        Dog9 d = new Dog9();

        System.out.println(m instanceof Animal9);
        System.out.println(d instanceof Mammal9);
        System.out.println(d instanceof Animal9);
        System.out.println(m instanceof Dog9);
        System.out.println(a instanceof Dog9);
        System.out.println(a instanceof Mammal9);
        System.out.println(r instanceof Mammal9);
        System.out.println(r instanceof Animal9);
        System.out.println(r instanceof Reptile9);
        System.out.println(r instanceof Dog9);
    }
}
