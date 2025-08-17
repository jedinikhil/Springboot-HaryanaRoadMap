package in.sp.main.model;

import jakarta.persistence.*;

@Entity
@Table(name = "routes")
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String startCity;
    private String endCity;
    private int distance;
    private int time;
    private int cost;

    public Route() {}

    public Route(String startCity, String endCity, int distance, int time, int cost) {
        this.startCity = startCity;
        this.endCity = endCity;
        this.distance = distance;
        this.time = time;
        this.cost = cost;
    }

    public Long getId() { return id; }
    public String getStartCity() { return startCity; }
    public String getEndCity() { return endCity; }
    public int getDistance() { return distance; }
    public int getTime() { return time; }
    public int getCost() { return cost; }
    
    public void setStartCity(String startCity) { this.startCity = startCity; }
    public void setEndCity(String endCity) { this.endCity = endCity; }
    public void setDistance(int distance) { this.distance = distance; }
    public void setTime(int time) { this.time = time; }
    public void setCost(int cost) { this.cost = cost; }
}
