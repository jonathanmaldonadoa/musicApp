package com.music.musicApi.persistence;

import com.music.musicApi.domain.entity.Cancion;
import java.util.Arrays;
import java.util.List;

public class CancionesEjemplo {
    public static List<Cancion> obtenerCancionesEjemplo() {
        Cancion c1 = new Cancion();
        c1.setTitulo("Imagine");
        c1.setArtista("John Lennon");
        c1.setAlbum("Imagine");
        c1.setAnno("1975");
        c1.setGenero("Rock");

        Cancion c2 = new Cancion();
        c2.setTitulo("Bohemian Rhapsody");
        c2.setArtista("Queen");
        c2.setAlbum("A Night at the Opera");
        c2.setAnno("1975");
        c2.setGenero("Rock");

        Cancion c3 = new Cancion();
        c3.setTitulo("Billie Jean");
        c3.setArtista("Michael Jackson");
        c3.setAlbum("Thriller");
        c3.setAnno("1975");
        c3.setGenero("Pop");

        return Arrays.asList(c1, c2, c3);
    }
}
