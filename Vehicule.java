public class Vehicule {
    private int year;
    private String model;
    private String marque;
    private String type;

    public Vehicule(int year, String marque, String model, String type) {
        this.year = year;
        this.marque = marque;
        this.model = model;
        this.type = type;
    }

    public String details() {
        return getType() + " " + getMarque() + " " + getModel() + " " + getYear();

    }


    void start() {
        System.out.println(getMarque() + " " + getModel() + " a démarré");
    }

    void stop() {
        System.out.println(getMarque() + " " + getModel() + " s'est arrêté");
    }

    // getters & setters
    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
