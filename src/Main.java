

public class Main {

    public static void main(String[] args) throws Exception {

        Carte c1 =
                new Carte(1, "Ion", "Rebreanu");

        // salvare BD
        CarteRepository repo = new CarteRepository();
        repo.save(c1);

        // reflection
        ReflectionExample.modificaTitlu(c1,
                "Padurea Spanzuratilor");

        System.out.println(c1);

        // server TCP
        LibraryServer server = new LibraryServer();
        server.start();
    }
}