package com.example.listycitylab6;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Returns the city name
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compare cities lexicographically by their city names
     * @param o City to compare
     * @return 0 if the two city names are lexicographically identical, {@literal <0} if this.city name precedes the comparing city name, >0 if this.city name follows the comparing city name
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Compare if city and the object to compare with are identical based on the city name and province
     * @param o Object to compare
     * @return True if the city objects are identical or if the city name AND province name are the same lexicographically.
     * False if the city and object class are not the same or if the city name OR province name are not the same lexicographically
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        City cityToCompare = (City) o;
        return this.city == cityToCompare.city && this.province == cityToCompare.province;
    }
}

