package com.example.listycity;

import androidx.annotation.NonNull;

/**
 * Represents a city with a name and province.
 * This class implements Comparable to allow sorting by city name.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * Constructs a new City with the specified name and province.
     *
     * @param city the name of the city
     * @param province the province where the city is located
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city.
     *
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province where the city is located.
     *
     * @return the province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city for ordering.
     * Cities are compared alphabetically by their city name.
     *
     * @param o the city to be compared
     * @return a negative integer, zero, or a positive integer as this city's name
     *         is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Compares this city to another object for equality.
     * Two cities are considered equal if they have the same city name and province.
     *
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Returns a hash code value for this city.
     * The hash code is computed based on the city name and province.
     *
     * @return a hash code value for this city
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}