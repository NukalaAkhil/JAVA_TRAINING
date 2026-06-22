
package model;

public class Theatre {

    private int theatreId;
    private String theatreName;
    private String city;

    public Theatre() {
    }

    public Theatre(String theatreName, String city) {
        this.theatreName = theatreName;
        this.city = city;
    }

    public int getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(int theatreId) {
        this.theatreId = theatreId;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public String getCity() {
        return city;
    }
    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public void setCity(String city) {
        this.city = city;
    }
}