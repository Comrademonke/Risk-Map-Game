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

  @Override
  public int hashCode() {
    // Generates hash code for country names
    final int prime = 31;
    int result = 1;
    result = prime * result + ((name == null) ? 0 : name.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    // compares hash code for country names
    if (this == obj) return true;
    if (obj == null) return false;
    if (getClass() != obj.getClass()) return false;
    Country other = (Country) obj;
    if (name == null) {
      if (other.name != null) return false;
    } else if (!name.equals(other.name)) return false;
    return true;
  }
}
