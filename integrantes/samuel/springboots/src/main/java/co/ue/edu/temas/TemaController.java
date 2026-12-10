
package co.ue.edu.temas;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/materias/{materiaId}/temas")
public class TemaController {
	private final TemaService service;

	public TemaController(TemaService service) {
		this.service = service;
	}

	@GetMapping
	public List<TemaEntitie> listar(@PathVariable("usuarioId") Long usuarioId,
			@PathVariable("materiaId") Long materiaId) {
		return service.listar(usuarioId, materiaId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<TemaEntitie> buscar(@PathVariable("usuarioId") Long usuarioId,
			@PathVariable("materiaId") Long materiaId, @PathVariable("id") Long id) {
		return ResponseEntity.of(service.buscar(usuarioId, materiaId, id));
	}

	@PostMapping
	public ResponseEntity<TemaEntitie> crear(@PathVariable("usuarioId") Long usuarioId,
			@PathVariable("materiaId") Long materiaId, @RequestBody TemaEntitie tema) {
		TemaEntitie creado = service.guardar(usuarioId, materiaId, tema);
		return ResponseEntity.status(HttpStatus.CREATED).body(creado);

	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<TemaEntitie> actualizar(
	        @PathVariable("usuarioId") Long usuarioId,
	        @PathVariable("materiaId") Long materiaId,
	        @PathVariable("id") Long id,
	        @RequestBody TemaEntitie tema) {

	    return ResponseEntity.of(
	        service.actualizar(usuarioId, materiaId, id, tema)
	    );
	
}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(
	        @PathVariable("usuarioId") Long usuarioId,
	        @PathVariable("materiaId") Long materiaId,
	        @PathVariable("id") Long id) {

	    if (service.eliminar(usuarioId, materiaId, id)) {
	        return ResponseEntity.noContent().build();
	    }

	    return ResponseEntity.notFound().build();
	}
}
