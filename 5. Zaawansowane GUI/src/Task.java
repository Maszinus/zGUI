public class Task {
    private String nazwa;
    private boolean ukonczone;
    private String priorytet; // "Niski", "Normalny", "Wysoki"

    public Task(String nazwa, boolean ukonczone, String priorytet) {
        this.nazwa = nazwa;
        this.ukonczone = ukonczone;
        this.priorytet = priorytet;
    }

    public String getNazwa() { return nazwa; }
    public boolean isUkonczone() { return ukonczone; }
    public String getPriorytet() { return priorytet; }

    public void setNazwa(String nazwa) { this.nazwa = nazwa; }
    public void setUkonczone(boolean ukonczone) { this.ukonczone = ukonczone; }
    public void setPriorytet(String priorytet) { this.priorytet = priorytet; }
}
