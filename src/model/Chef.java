package model;

public class Chef {
    private String chefId;
    private String name;
    private String specialization;
    private boolean isAvailable;

    public Chef(String chefId, String name, String specialization) {
        this.chefId = chefId;
        this.name = name;
        this.specialization = specialization;
        this.isAvailable = true;
    }

    // Getters and setters
    public String getChefId() { return chefId; }
    public String getName() { return name; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}