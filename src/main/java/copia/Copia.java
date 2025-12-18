package copia;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pelicula.Pelicula;
import usuario.Usuario;

@Entity
@Table(name="copia")

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Copia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name="id_pelicula")
    private Pelicula pelicula;


    @ManyToOne
    @JoinColumn(name="id_usuario")
    private Usuario usuario;

    private String status;
    private String platform;
}
