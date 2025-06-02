package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Country {

  private String name;
  private String continent;
  private String fuelCost;
  private List<String> neighbours = new ArrayList<>();

  public Country(String name, String continent, String fuelCost) {
    this.name = name;
    this.continent = continent;
    this.fuelCost = fuelCost;
    neighbours = new ArrayList<>();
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

  public void addNeigbouringCountry(String neighbour) {
    neighbours.add(neighbour);
  }

  @Override
  public String toString() {
    return MessageCli.COUNTRY_INFO.getMessage(
        name, continent, fuelCost, String.valueOf(neighbours));
  }
}
