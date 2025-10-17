package com.example.listycitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *   This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *   Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This checks if a city is in the list
     * @param city
     *   This is the city to check if it exists within the list
     * @return A boolean based on if city list has the city
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This deletes a city from the list
     * @param city
     *   This is the city to delete in the list
     * @throws NoSuchElementException
     *  If the city is not in the list
     */
    public void delete(City city) {
        if (!this.hasCity(city)) {
            throw new NoSuchElementException("city not found");
        }
        cities.remove(city);
    }
    /**
     * This returns the number of cities in the list
     * @return Number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
