public class Elfo extends Personaje {
    public Elfo(String nombre, int años, String tipo, String poder, String secreto) {
        super(nombre, años, tipo, poder, secreto);
    }

    @Override
    public void usarPoder() {
        setPoder(getPoder());
        System.out.println("----------------------------------");
    }
}
