package com.example.peliculas;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final List<Pelicula> peliculas = new ArrayList<>();

    @PostConstruct
    public void init() {
        // Inicializamos la lista de películas con datos en memoria
        peliculas.add(new Pelicula(1L, "Inception", 2010, "Christopher Nolan", "Ciencia Ficción", "Un ladrón que se especializa en robar secretos corporativos a través de los sueños."));
        peliculas.add(new Pelicula(2L, "The Matrix", 1999, "Lana Wachowski, Lilly Wachowski", "Ciencia Ficción", "Un programador de computadoras descubre que el mundo en que vive es una simulación."));
        peliculas.add(new Pelicula(3L, "Pulp Fiction", 1994, "Quentin Tarantino", "Crimen", "Las vidas de dos gánsteres, un boxeador, la esposa de un mafioso y dos bandidos se entrelazan."));
        peliculas.add(new Pelicula(4L, "Forrest Gump", 1994, "Robert Zemeckis", "Drama", "La historia de un hombre con un coeficiente intelectual bajo que vive momentos cruciales de la historia de EE.UU."));
        peliculas.add(new Pelicula(5L, "The Shawshank Redemption", 1994, "Frank Darabont", "Drama", "Dos hombres encarcelados se unen a lo largo de los años, encontrando consuelo y redención."));
    }

    @GetMapping
    public ResponseEntity<List<Pelicula>> getAllPeliculas() {
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> getPeliculaById(@PathVariable Long id) {
        Optional<Pelicula> pelicula = peliculas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        return pelicula.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}