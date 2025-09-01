

public class Gato extends Animal implements nuevoSonido {
    private String maullido;
    
    public Gato(String maullido) {
        this.maullido = maullido;
    }

    @Override
    public String hacerSonido() {
        return "maullido";
    }
    @Override
    public void cambiarSonido() {
        System.out.println("El sonido del gato ha sido cambiado a: Meow Meow");
    }
}
