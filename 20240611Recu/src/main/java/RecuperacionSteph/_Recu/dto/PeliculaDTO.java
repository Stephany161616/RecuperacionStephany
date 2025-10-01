package RecuperacionSteph._Recu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@EqualsAndHashCode

public class PeliculaDTO {

    private Long Id;
    @NotBlank(message = "El nombre de la pelicula es obligatoria")


    private String Titulo;

    private String Director;
    private Long Ano;

    private String Genero;
    private Long Duracion_minutos;
    private Long Puntuacion;


}
