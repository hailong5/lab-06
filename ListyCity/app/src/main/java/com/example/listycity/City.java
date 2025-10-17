package com.example.listycity;

/**
 * This is a class that defines a City.
 * Each City has a name and a province.
 */
public class City implements Comparable<City> {
    /** The name of the city */
    private String city;

    /** The name of the province */
    private String province;

    /**
     * Creates a City object with the given city and province.
     *
     * @param city The name of the city.
     * @param province The name of the province.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return The city name.
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return The province name.
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares two City objects by their city name lexicographically.
     *
     * @param o The City object to compare to.
     * @return A negative integer, zero, or a positive integer if this city's name
     *         is less than, equal to, or greater than the specified city's name.
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Determines whether two City objects are equal based on city and province names.
     *
     * @param obj The object to compare.
     * @return true if both city and province names are equal, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof City)) return false;
        City cityObj = (City) obj;
        return this.city.equals(cityObj.getCityName())
                && this.province.equals(cityObj.getProvinceName());
    }

    /**
     * Returns a hash code for this City.
     *
     * @return A hash code based on city and province names.
     */
    @Override
    public int hashCode() {
        return (city + province).hashCode();
    }
}
