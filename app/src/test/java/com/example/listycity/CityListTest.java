package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CityListTest {
    public CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    public City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * This method tests the add method in the CityList class, with valid argument
     *
     */
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    /**
     * This method tests the add method in the CityList class, with illegal argument
     *
     */
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    /**
     * This method tests the getCities method in the CityList class
     */
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
// This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
// is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
// This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
// Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /**
     * Test to see whether hasCity() method is correct
     * Tests if the method correctly identifies when a city belongs in the list
     */
    @Test
    void testHasCity() {
        CityList cityList = new CityList();
        City city1 = new City("Edmonton", "Alberta");
        City city2 = new City("Calgary", "Alberta");

        cityList.add(city1);

        // Test with city that exists
        assertTrue(cityList.hasCity(city1));

        // Test with city that doesn't exist
        assertFalse(cityList.hasCity(city2));

        // Test with equivalent city (tests equals() and hashCode())
        City city3 = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(city3));
    }

    // ===== delete() Tests =====

    /**
     * Test to see if delete() method actually removes city from the list
     */
    @Test
    void testDeleteRemovesCityFromList() {
        CityList cityList = new CityList();
        City city = new City("Montreal", "Quebec");
        cityList.add(city);

        cityList.delete(city);

        assertFalse(cityList.hasCity(city));
    }

    /**
     * Test to see if the exception is actually thrown when city not found
     */
    @Test
    void testDeleteThrowsException() {
        CityList cityList = new CityList();
        City city1 = new City("Ottawa", "Ontario");
        City city2 = new City("Halifax", "Nova Scotia");

        cityList.add(city1);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city2);
        });
    }

    // ===== countCities() Tests =====

    /**
     * Test to see whether countCities() method is correct
     */
    @Test
    void testCountCities() {
        CityList cityList = new CityList();

        // Test empty list
        assertEquals(0, cityList.countCities());

        // Test with one city
        City city1 = new City("Toronto", "Ontario");
        cityList.add(city1);
        assertEquals(1, cityList.countCities());

        // Test with multiple cities
        City city2 = new City("Vancouver", "British Columbia");
        cityList.add(city2);
        assertEquals(2, cityList.countCities());
    }
}
