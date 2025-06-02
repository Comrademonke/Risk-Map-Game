package nz.ac.auckland.se281;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** This class is the main entry point. */
public class MapEngine {

  private Map<String, Country> fullCountryInformation = new HashMap<>();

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
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    String input = Utils.scanner.nextLine();

    MessageCli.COUNTRY_INFO.printMessage(
        input, "Asia", "3", "[Middle East, Afghanistan, China, Siam]");
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
