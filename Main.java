public class Main {
    public static void main(String[] args) {
        Personaje personaje = new Personaje("Paulo", 87, "Mounstruo", "ver el futuro", "999..");
        Hada hada = new Hada("Heidy", 200, "hada mágica", "inteligencia", "...");
        Mago mago = new Mago("Dan", 350, "Mago", "invisibilidad", "123...");
        Elfo elfo = new Elfo("José", 500, "Elfo chistoso", "volar", "abc...");

        Personaje[] listaPersonajes = {personaje, hada, mago, elfo};

        for (Personaje v : listaPersonajes) {
            v.verInfo();
            v.usarPoder();
            System.out.println("-------------------");
        }
    }
}

