package com.javaintroduction;

public class Movie {

	static int movieID = 101;
	String movieName = "Pushpa";
	String industry = "Tollywood";
	
	
	public static void main(String[] args) {
       movieID= 102;
//       movieName = "RRR";
//       industry = "Tollywood";
       Movie obj = new Movie();
       System.out.println(Movie.movieID);
       System.out.println(obj.movieName);
       System.out.println(obj.industry);
       System.out.println(obj.movieID);
       System.out.println(movieID);

       
       
       

       
       
	}

}
