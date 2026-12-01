package co.ue.edu.materias;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/materias")
public class MateriaController {
	// Servicio que contiene la lógica de las materias.
	private final MateriaService service;

	public MateriaController(MateriaService service) {
		this.service = service;
	}
	// Recibe el ID del usuario y devuelve su lista de materias.

	@GetMapping
	public List<MateriaEntitie> listar(@PathVariable("usuarioId") Long usuarioId) {
		return service.listar(usuarioId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<MateriaEntitie> buscar(@PathVariable("usuarioId") Long usuarioId,
			@PathVariable("id") Long id) {
		return ResponseEntity.of(service.buscar(usuarioId, id));
	} // se buscan dos cosas: id de usuario y de materia devuelve un Optional, porque la materia puede existir o no.

	@PostMapping  
	// Recibe los datos de una materia y solicita guardarla
	public ResponseEntity<MateriaEntitie> crear(@PathVariable("usuarioId") Long usuarioId,
			@RequestBody MateriaEntitie materia) { // el requestbody Le dice a Spring que tome el JSON 
		//enviado por Postman y lo convierta en un objeto MateriaEntitie

		materia.setUsuarioId(usuarioId);
		MateriaEntitie creada = service.guardar(materia);
		return ResponseEntity.status(HttpStatus.CREATED).body(creada);
	}

	@PutMapping("/{id}")  // Recibe los nuevos datos y solicita actualizar la materia
	public ResponseEntity<MateriaEntitie> actualizar(@PathVariable("usuarioId") Long usuarioId,
			@PathVariable("id") Long id, @RequestBody MateriaEntitie materia) {
		return ResponseEntity.of(service.actualizar(usuarioId, id, materia));
	}

	@DeleteMapping("/{id}") // Solicita eliminar una materia por su ID
	public ResponseEntity<Void> eliminar(@PathVariable("usuarioId") Long usuarioId, @PathVariable("id") Long id) {
		if (service.eliminar(usuarioId, id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> datosInvalidos(IllegalArgumentException e) {
		return ResponseEntity.badRequest().body(e.getMessage());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<String> conflicto() {
		return ResponseEntity.status(HttpStatus.CONFLICT).body("Revisa el usuario y los registros relacionados.");
	}
}