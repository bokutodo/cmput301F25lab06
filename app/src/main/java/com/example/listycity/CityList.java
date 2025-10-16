package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class holds the City type objects in a list
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a City object to the cities list
     * @param city this is the object to be added
     * @throws IllegalArgumentException if the object is already in the list
     */
    public void add(City city) {
        if(cities.contains(city))
            throw new IllegalArgumentException();
        cities.add(city);
    }

    /**
     * This returns a sorted list of City objects
     *
     * @return Returns a sorted list of City objects
     */
    public List<City> getCities() {
        List<City> list=cities;
        Collections.sort(list);
        return list;
    }


    /**
     * This method checks if a City object is in the list
     *
     * @param city
     * @return
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This method deletes a City object from the list
     *
     * @param city this is the object to be deleted
     * @throws IllegalArgumentException if the object is not in the list
     */
    public void delete(City city) {
        if (cities.contains(city)) cities.remove(city);
        else throw new IllegalArgumentException();
    }

    /**
     * This method returns the number of City objects in the list
     *
     * @return Returns the number of City objects in the list
     */
    public int countCities(){
        return cities.size();
    }
}





