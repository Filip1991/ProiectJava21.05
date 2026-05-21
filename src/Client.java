import java.util.ArrayList;
import java.util.List;

public class Client {

    private int id;
    private String nume;

    private List<Carte> cartiImprumutate = new ArrayList<>();

    public Client(int id, String nume) {
        this.id = id;
        this.nume = nume;
    }

    public void imprumutaCarte(Carte carte) {
        cartiImprumutate.add(carte);
    }

    public List<Carte> getCartiImprumutate() {
        return cartiImprumutate;
    }

    @Override
    public String toString() {
        return id + " " + nume;
    }
}