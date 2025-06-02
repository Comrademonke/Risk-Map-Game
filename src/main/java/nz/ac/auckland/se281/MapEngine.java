package nz.ac.auckland.se281;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** This class is the main entry point. */
public class MapEngine {

  private Map<String, Country> fullCountryInformation = new HashMap<>();
  private Graph<String> countryGraph = new Graph<>();

  public MapEngine() {
    // add other code here if you wan
    loadMap(); // keep this mehtod invocation
  }

  /** invoked one time only when constracting the MapEngine class. */
  private void loadMap() {

    List<String> countries = Utils.readCountries();
    List<String> adjacencies = Utils.readAdjacencies();

    // Creates a HashMap for the name of the country and the information
    for (String country : countries) {
      String[] countryInfo;
      countryInfo = country.split(",");

      Country newCountry = new Country(countryInfo[0], countryInfo[1], countryInfo[2]);
      fullCountryInformation.put(countryInfo[0], newCountry);
    }

    // Creates a graph for the country and its neighbours
    for (String adjacent : adjacencies) {
      String[] neighbouringCountries;
      neighbouringCountries = adjacent.split(",");

      countryGraph.addVertex(neighbouringCountries[0]);
      // Adds neighbours to countries
      for (String neigbouringCountry : neighbouringCountries) {
        // Skip first iteration
        if (neighbouringCountries[0] == neigbouringCountry) {
          continue;
        }

        countryGraph.addEdge(neighbouringCountries[0], neigbouringCountry);

        // Add to country ArrayList
        for (String countryName : fullCountryInformation.keySet()) {
          if (countryName.equals(neighbouringCountries[0])) {
            fullCountryInformation.get(countryName).addNeigbouringCountry(neigbouringCountry);
          }
        }
      }
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    MessageCli.INSERT_COUNTRY.printMessage();

    String input = Utils.scanner.nextLine();
    String inputFormat = input.trim();

    System.out.println(fullCountryInformation.get(inputFormat));
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
