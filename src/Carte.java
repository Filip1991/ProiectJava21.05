public class Carte {

    private int id;
    private String titlu;
    private String autor;

    public Carte(int id, String titlu, String autor) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getAutor() {
        return autor;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return id + " " + titlu + " - " + autor;
    }
}
