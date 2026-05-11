import com.sun.security.jgss.GSSUtil;

public class Main {
    public static void main(String[] args) {
        System.out.println("Fichas de Mascotas");
        System.out.println("=============================");
    Mascota mascota1 = new Mascota("Max","Perro",3,9.3);
    Mascota mascota2 = new Mascota("Juanin","gato",6,6.7);
    Mascota mascota3 = new Mascota("Dexter","Hamster",1,1.2);


    mascota1.mostrarinfo();
        System.out.println("=============================");
    mascota2.mostrarinfo();
        System.out.println("=============================");
    mascota3.mostrarinfo();
        System.out.println("=============================");
    mascota1.comer();
    mascota1.banando();

        System.out.println("\nPeso actual: "+mascota1.getPeso());
        mascota1.setPeso(9.8);
        System.out.println("\nNuevo peso: "+mascota1.getPeso());


    }
}