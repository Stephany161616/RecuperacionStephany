package RecuperacionSteph._Recu.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity @Table(name = "PELICULAS")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE,generator="seq_peliculas_id")
    @SequenceGenerator(
            name="seq_peliculas_id",
            sequenceName = "SEQ_PELICULAS_ID",
            allocationSize = 1
    )

    private Long Id;

    @Column( name ="TITULO", nullable = false, length = 100)
    private String Titulo;
    @Column(name = "DIRECTOR", nullable = false, length = 100)
    private String Director;
    @Column (name= "AÑO")
    private Long Ano;
    @Column(name= "GENERO", nullable = false , length = 100)
    private String Genero;
    @Column (name = "DURACION_MINUTOS")
    private Long Duracion_minutos;
    @Column (name ="PUNTUACION")
    private Long Puntuacion;




}
