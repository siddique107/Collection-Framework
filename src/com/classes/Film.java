package com.classes;

public class Film {
	private String filmName;
	private int releaseYear;
	private String genre;
	private String language;
	private double imbdRating;
	
	
	public Film(String filmName, int releaseYear, String genre, String language, double imbdRating) {
		super();
		this.filmName = filmName;
		this.releaseYear = releaseYear;
		this.genre = genre;
		this.language = language;
		this.imbdRating = imbdRating;
	}


	@Override
	public String toString() {
		return "Film [filmName=" + filmName + ", releaseYear=" + releaseYear + ", genre=" + genre + ", language="
				+ language + ", imbdRating=" + imbdRating + "]";
	}


	public String getFilmName() {
		return filmName;
	}


	

}
