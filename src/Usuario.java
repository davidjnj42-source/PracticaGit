public class Usuario {

    private String nombre;
    private int edad;
    private String email;

    public Usuario(String nombre, int edad, String email) {
        this.nombre = nombre;
    }

    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarUsuario() {
        System.out.println("Usuario desde MAIN: " + nombre + " Edad: " + edad);
    }

    public void saludar(){
        System.out.println("Hola soy " + nombre);
    }
}