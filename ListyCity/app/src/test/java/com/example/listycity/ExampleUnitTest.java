package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the CityList class.
 */
class CityListTest {

    /** Creates a mock CityList containing one City */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /** Creates a mock City */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /** Tests adding cities to the list */
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    /** Tests that adding a duplicate city throws an exception */
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> cityList.add(city));
    }

    /** Tests that cities are returned in sorted order */
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /** Tests that hasCity returns correct results */
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "British Columbia");
        assertTrue(cityList.hasCity(mockCity()));
        assertFalse(cityList.hasCity(city));
    }

    /** Tests deleting cities and handling non-existent deletions */
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = mockCity();
        cityList.delete(city);
        assertEquals(0, cityList.countCities());
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(city));
    }

    /** Tests the countCities method */
    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Toronto", "Ontario"));
        assertEquals(2, cityList.countCities());
    }
}
