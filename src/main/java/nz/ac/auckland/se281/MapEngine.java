package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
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

    // Checks for a valid input
    String inputFormat = isValidInput();
    System.out.println(fullCountryInformation.get(inputFormat));
  }

  private void doesCountryExist(String input) throws CountryExceptions {
    if ((!fullCountryInformation.containsKey(input))) {
      throw new CountryExceptions(MessageCli.INVALID_COUNTRY.getMessage(input));
    }
  }

  private String isValidInput() {
    // Try checking input and then catch exception
    while (true) {
      String input = Utils.scanner.nextLine();
      // Checks input and formats the input
      String inputFormat = input.trim();
      inputFormat = Utils.capitalizeFirstLetterOfEachWord(inputFormat);

      try {
        // Returns when country does exist
        doesCountryExist(inputFormat);
        return inputFormat;
      } catch (CountryExceptions e) {
        System.out.println(e.getMessage());
      }
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {
    // Checks for a valid starting country and a valid ending country
    MessageCli.INSERT_SOURCE.printMessage();
    String startingCountry = isValidInput();
    MessageCli.INSERT_DESTINATION.printMessage();
    String endingCountry = isValidInput();

    // Finding the fastest route
    List<String> fastestRoute = countryGraph.getFastestRoute(startingCountry, endingCountry);

    // Prints message based off fastest route size
    if (fastestRoute.size() == 1) {
      MessageCli.NO_CROSSBORDER_TRAVEL.printMessage();
    } else if (fastestRoute.size() >= 2) {
      MessageCli.ROUTE_INFO.printMessage(fastestRoute.toString());

      LinkedHashMap<String, Deque<String>> travelInformation = new LinkedHashMap<>();
      String lastContinent = null;

      // Finding the continents travelled
      for (String countryRoute : fastestRoute) {
        for (Country country : fullCountryInformation.values()) {
          // if country is found then get fuel cost and continent
          if (country.getName().equals(countryRoute)) {

            // HashMap for storing the continent and fuel cost
            travelInformation.putIfAbsent(country.getContinent(), new LinkedList<String>());
            travelInformation.get(country.getContinent()).add(country.getFuelCost());
            lastContinent = country.getContinent();
          }
        }
      }

      // Removes the first fuel cost and last fuel cost
      travelInformation.get(lastContinent).removeLast();
      for (String continent : travelInformation.keySet()) {
        travelInformation.get(continent).pop();
        break;
      }

      ArrayList<String> visitedContinents = new ArrayList<>();
      int journeyFuel = 0;
      String continentMostSpentFuel = null;
      int continentMostSpentFuelValue = -1;

      // sets the continent with the most spent fuel as the first continent
      for (String continent : travelInformation.keySet()) {
        continentMostSpentFuel = continent;
        break;
      }

      // finds the total fuel consumption and fuel consumption for each continent
      for (String continent : travelInformation.keySet()) {
        int totalContinentFuel = 0;
        for (String fuelCost : travelInformation.get(continent)) {
          totalContinentFuel = totalContinentFuel + Integer.valueOf(fuelCost);
          // Finds the continent with the most spent fuel and assigns the continent and fuel cost to
          // a variable
          if (totalContinentFuel > continentMostSpentFuelValue) {
            continentMostSpentFuelValue = totalContinentFuel;
            continentMostSpentFuel = continent;
          }
        }
        // calculates the total journey fuel from each continent
        journeyFuel = journeyFuel + totalContinentFuel;
        visitedContinents.add(continent + " (" + totalContinentFuel + ")");
      }

      // If no fuel is spent on the journey then set max as 0
      if (continentMostSpentFuelValue == -1) {
        continentMostSpentFuelValue = 0;
      }

      MessageCli.FUEL_INFO.printMessage(String.valueOf(journeyFuel));
      MessageCli.CONTINENT_INFO.printMessage(visitedContinents.toString());
      MessageCli.FUEL_CONTINENT_INFO.printMessage(
          continentMostSpentFuel + " (" + continentMostSpentFuelValue + ")");
    }
  }
}
