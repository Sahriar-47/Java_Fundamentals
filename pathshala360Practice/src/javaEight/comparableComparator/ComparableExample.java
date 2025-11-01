package javaEight.comparableComparator;

import java.rmi.MarshalledObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Movie implements Comparable<Movie> {
    private String name;
    private double rating;
    private int year;
    public Movie(String name, double rating, int year) {
        this.name = name;
        this.rating = rating;
        this.year = year;
    }
    public String getName(){ return name; }
    public double getRating() { return rating; }
    public int getYear() { return year; }

    @Override
    public int compareTo(Movie m) {
        return this.year - m.year;
    }

    @Override
    public String toString() {
        return "\nmovie name: "+name
                +" rating: "+rating
                +" released year: "+year;
    }
}
public class ComparableExample {
    public static void main(String[] args) {
        List<Movie> li = new ArrayList<>();
        li.add(new Movie("Pirates", 10, 2003));
        li.add(new Movie("Star Wars", 8.7, 1977));
        li.add(new Movie("Titanic", 9, 1999));

        Collections.sort(li);
        System.out.println("Movies after sorting by year: ");
        System.out.println(li);
//        for(Movie m: li) {
//            System.out.println(m.getName()+" "+ m.getRating()+" "+ m.getYear());
//        }
    }
}
