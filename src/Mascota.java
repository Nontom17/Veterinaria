public class Mascota {

    private String nombre;
    private String tipo;
    private int edad;
    private Double peso;

    public Mascota(String nombre, String tipo, int edad, Double peso){
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
        this.peso = peso;
    }

    public void comer(){
        System.out.println(nombre + " Esta comiendo");
    }
    public void banando(){
    System.out.println(nombre+" Se esta banando");
    }

    public void mostrarinfo(){
        System.out.println("\nNombre: "+nombre);

        System.out.println("\nTipo: "+tipo);

        System.out.println("\nEdad: "+edad);

        System.out.println("\nPeso: "+peso);
    }

    public String nombre(){
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getEdad() {
        return edad;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

}


