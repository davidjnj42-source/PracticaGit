public class Usuario {

    private String nombre;
    private int edad;

    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarUsuario() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }

    public void saludar(){
        System.out.println("Hola soy " + nombre);
    }
}