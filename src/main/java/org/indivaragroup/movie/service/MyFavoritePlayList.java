package org.indivaragroup.movie.service;

import org.indivaragroup.movie.japan.dto.RemuSuzumori;

import java.util.ArrayList;
import java.util.Date;

public class MyFavoritePlayList {

    public void getMyPlayList(){
        ArrayList<RemuSuzumori> allMovies = new ArrayList<>();

        // dummy data menggunakan for
        for (int i = 1; i <= 10; i++) {

            String code = "SONE-00" + i;

            int year;

            if (i <= 5) {
                year = 2024;
            } else {
                year = 2027;
            }

            Date releaseDate = new Date(year - 1900, 0, i);

            RemuSuzumori movie = new RemuSuzumori(code, releaseDate);

            allMovies.add(movie);
        }



        ArrayList<RemuSuzumori> filteredMovies = new ArrayList<>();

        // cek tanggal dibawah 2026
        for (int i = 0; i < allMovies.size(); i++) {

            RemuSuzumori movie = allMovies.get(i);

            int releaseYear =
                    movie.getReleaseDate().getYear() + 1900;

            if (releaseYear < 2026) {
                filteredMovies.add(movie);
            }
        }

        // tampilkan hasil
        for (int i = 0; i < filteredMovies.size(); i++) {

            RemuSuzumori movie = filteredMovies.get(i);

            System.out.println(
                    movie.getReleaseCode()
                            + " - "
                            + movie.getReleaseDate()
            );
        }
    }
}
