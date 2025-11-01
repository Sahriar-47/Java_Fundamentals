package javaEight.comparableComparator;

import java.rmi.MarshalledObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Movie2{
    private String name;
    private double rating;
    private int year;
    public Movie2(String name, double rating, int year) {
        this.name = name;
        this.rating = rating;
        this.year = year;
    }
    public String getName(){ return name; }
    public double getRating() { return rating; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return "\nmovie name: "+name
                +" rating: "+rating
                +" released year: "+year;
    }
}

class Rating implements Comparator<Movie2> {
    @Override
    public int compare(Movie2 m1, Movie2 m2) {
        return Double.compare(m2.getRating(), m1.getRating());
    }
}
class NameCompare implements Comparator<Movie2> {
    @Override
    public int compare(Movie2 m1, Movie2 m2) {
        return m1.getName().compareTo(m2.getName());
    }
}
public class ComparatorExample {
    public static void main(String[] args) {
        List<Movie2> li = new ArrayList<>();
        li.add(new Movie2("Pirates", 10, 2003));
        li.add(new Movie2("Star Wars", 8.7, 1977));
        li.add(new Movie2("Titanic", 9, 1999));

        Collections.sort(li, new Rating());
//        ***we can dirrect use lamda expression without creating class.
//        Collections.sort(li, (m1, m2) -> Double.compare(m1.getRating(), m2.getRating()));
        System.out.println("Movies after sorting by rating: ");
        System.out.println(li);

        Collections.sort(li, new NameCompare());
//        ***we can dirrect use lamda expression without creating class.
//        Collections.sort(li, (m1, m2) -> m1.getName().compareTo(m2.getName()));
        System.out.println("Movies after soting by name: ");
        System.out.println(li);


//        for(Movie m: li) {
//            System.out.println(m.getName()+" "+ m.getRating()+" "+ m.getYear());
//        }
    }
}

