public class Personaje {
    private String nombre;
    private int años;
    private String tipo;
    private String poder;
    private String secreto;

    public Personaje(String nombre, int años, String tipo, String poder, String secreto) {
        this.nombre = nombre;
        this.años = años;
        this.tipo = tipo;
        this.poder = poder;
        this.secreto = secreto;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAños() {
        return años;
    }

    public void setAños(int años) {
        this.años = años;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public String getSecreto() {
        return secreto;
    }

    public void setSecreto(String secreto) {
        this.secreto = secreto;
    }

    public void verInfo() {
        System.out.println("El nombre del  peronaje es " + nombre + ", tiene " + años + " y es un " + tipo
                + ", su poder es " + poder + " y su secreto es " + secreto + ".");
    }

    public void usarPoder() {
        System.out.println("El personaje esta haciendo uso de su poder");
    }

}

