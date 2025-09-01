

public class Perro extends Animal implements nuevoSonido {
    private String ladrido;
    
    public Perro(String ladrido) {
        this.ladrido = ladrido;
    }
    @Override
    public String hacerSonido() {
        return "ladrido";
    }
    @Override
    public void cambiarSonido() {
        System.out.println("El sonido del perro ha sido cambiado a: Woof Woof");
    }
}
