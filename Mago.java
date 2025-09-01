public class Mago extends Personaje {
    public Mago(String nombre, int años, String tipo, String poder, String secreto) {
        super(nombre, años, tipo, poder, secreto);
    }

    @Override
    public void usarPoder() {
        setPoder(getPoder());
        System.out.println("El personaje esta haciendo uso de su poder.");
    }
}
