

public class Main {
    public static void main(String[] args) {
        Animal perro = new Perro("Guau Guau");
        Animal gato = new Gato("Miau Miau");
        
        System.out.println("El perro hace: " + perro.hacerSonido());
        System.out.println("El gato hace: " + gato.hacerSonido());

        
        System.out.println("El perro ahora hace: Woof Woof");
        System.out.println("El gato ahora hace: Meow Meow");
    }
}
