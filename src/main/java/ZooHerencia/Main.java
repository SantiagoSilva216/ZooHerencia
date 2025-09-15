package ZooHerencia;

public class Main {
    public static void main(String[] args) {
        Veterinaria vet = new Veterinaria(new Consultorio("Centro"));
        Perro perro = new Perro("Firu", new Collar("Rojo"));
        Gato gato = new Gato("Misu");

        vet.atender(perro);
        vet.atender(gato);

        Animal a = new Perro("Rocky", new Collar("Azul"));
        if (a instanceof Perro) {
            Perro p = (Perro) a;
            p.mostrarCollar();
        }

        MiCaja<Animal> miCaja = new MiCaja<>();
        miCaja.guardar(gato);
        Animal guardado = miCaja.obtener();
        vet.atender(guardado);
    }
}