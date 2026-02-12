public class Citizen {
    private String citizenId;
    private String name;

    public Citizen(String citizenId, String name) {
        this.citizenId = citizenId;
        this.name = name;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getName() {
        return name;
    }

    public String toFileString() {
        return citizenId + "," + name;
    }

    public static Citizen fromFileString(String data) {
        String[] parts = data.split(",");
        return new Citizen(parts[0], parts[1]);
    }
}
