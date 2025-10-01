package RecuperacionSteph._Recu.service;

import RecuperacionSteph._Recu.Repository.PeliculaRepository;
import RecuperacionSteph._Recu.dto.PeliculaDTO;
import RecuperacionSteph._Recu.entity.PeliculaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {
    @Autowired
    private PeliculaRepository repo;

    public List <PeliculaDTO> listar (){
        return repo.findAll().stream().map(this::toDTO).toList();
    }
    //METODO PARA BUSCAR POR ID
    public PeliculaDTO buscarPorId (Long id){
        return repo.findById(id)
                .map(this ::toDTO)
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada" + id));

    }
    //METODO PARA ACTUALIZAR UN PELI
    public PeliculaDTO actualizar(Long id, PeliculaDTO dto){
        PeliculaEntity entity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada por id " + id));
        entity.setTitulo(dto.getTitulo());
        entity.setDirector(dto.getDirector());
        entity.setAno(dto.getAno());
        entity.setGenero(dto.getGenero());
        entity.setDuracion_minutos(dto.getDuracion_minutos());
        entity.setPuntuacion(dto.getPuntuacion());

        return toDTO (repo.save(entity));
    }

    //METODO PARA ELIMINAR UNA PELICULA

    public boolean eliminar(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true ;
        }
        return false;
    }

    private PeliculaDTO toDTO (PeliculaEntity e){
        return new PeliculaDTO(e.getId(), e.getTitulo(), e.getDirector(), e.getDirector(), e.getAno(), e.getGenero(), e.getDuracion_minutos(), e.getPuntuacion());

    }

    private PeliculaEntity toEntity(PeliculaDTO dto){
        return new PeliculaEntity(dto.getId(), dto.getTitulo(), dto.getDirector(), dto.getAno(), dto.getGenero(), dto.getDuracion_minutos(), dto.getPuntuacion());
    }
}
