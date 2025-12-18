package pelicula;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="pelicula")

@Data
@AllArgsConstructor
@NoArgsConstructor


public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int  id;
    private String title;
    private String genre;
    private Integer year;
    private String description;
    private String director;
}
