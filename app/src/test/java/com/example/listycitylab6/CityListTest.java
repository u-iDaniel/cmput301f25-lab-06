package com.example.listycitylab6;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

public class CityListTest {
    private CityList cityList;
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @BeforeEach
    void setup() {
        cityList = mockCityList();
    }

    @Test
    void testAdd() {
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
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

    @Test
    void testHasCity() {
        assertTrue(cityList.hasCity(mockCity()));
    }

    @Test
    void testDeleteCity() {
        cityList.delete(mockCity());
        assertFalse(cityList.getCities().contains(mockCity()));
    }

    @Test
    void testDeleteCityException() {
        assertThrows(NoSuchElementException.class, () -> {
            cityList.delete(new City("LOLOL", "I DONT EXIST :(, BUT I MATTER!!!! :D"));
             // um actually by definition if you don't exist you do not occupy space therefore you do not classify as matter
        });
    }

    @Test
    void testCountCities() {
        assertEquals(1, cityList.countCities());
    }
}
