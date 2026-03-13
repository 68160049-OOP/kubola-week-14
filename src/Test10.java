public class Test10 {
    public static void main(String args[]){
        Animal10 a1,a2,a3,a4;
        a1 = new Dog10();
        a2 = new Mammal10();
        a3 = new Reptile10();
        a4 = new Animal10();

        System.out.println(a1 instanceof Animal10);
        System.out.println(a1 instanceof Mammal10);
        System.out.println(a1 instanceof Reptile10);
        System.out.println(a1 instanceof Dog10);
        System.out.println(a2 instanceof Animal10);
        System.out.println(a2 instanceof Dog10);
        System.out.println(a2 instanceof Reptile10);
        System.out.println(a2 instanceof Mammal10);
        System.out.println(a3 instanceof Mammal10);
        System.out.println(a3 instanceof Animal10);
        System.out.println(a3 instanceof Dog10);
        System.out.println(a3 instanceof Reptile10);
        System.out.println(a4 instanceof Mammal10);
        System.out.println(a4 instanceof Dog10);
        System.out.println(a4 instanceof Animal10);
        System.out.println(a4 instanceof Reptile10);
    }
}
