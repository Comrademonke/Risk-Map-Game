package nz.ac.auckland.se281;

public class Country {

  private String name;
  private String continent;
  private String fuelCost;

  public Country(String name, String continent, String fuelCost) {
    this.name = name;
    this.continent = continent;
    this.fuelCost = fuelCost;
  }

  public String getName() {
    return name;
  }

  public String getFuelCost() {
    return fuelCost;
  }

  public String getContinent() {
    return continent;
  }
}
