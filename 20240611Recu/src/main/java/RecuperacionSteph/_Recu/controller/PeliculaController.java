package RecuperacionSteph._Recu.controller;


import RecuperacionSteph._Recu.dto.PeliculaDTO;
import RecuperacionSteph._Recu.service.PeliculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pelicula")
public class PeliculaController {

    @Autowired
    private PeliculaService service ;

    //GET
    @GetMapping()
    public List<PeliculaDTO> listar (){
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obetener (@PathVariable Long id){
        try{
            return ResponseEntity.ok(service.buscarPorId(id));
        }catch(Exception e){
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }

    //Crear
    public ResponseEntity<?> crear (@Valid @RequestBody PeliculaDTO dto){
        return ResponseEntity.ok(service.crear(dto));
    }
    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id , @Valid .@RequestBody PeliculaDTO dto){
        try {
            return ResponseEntity.ok(service.actualizar(id,dto));

        }catch (Exception e){
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }
    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?>eliminar(@PathVariable Long id){
        if(service.eliminar(id)){
            return ResponseEntity.ok(Map.of("status", "success" , "message", "Pelicula ELiminada"));
        }
        return ResponseEntity.status(404).body(Map.of("error", "No encontrada"));
    }

}
