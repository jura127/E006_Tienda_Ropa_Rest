package com.ipartek.controlador;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.modelo.Talla;
import com.ipartek.servicio.TallaServicio;

@RestController
@RequestMapping("/api/v1/tallas")
public class TallaControlador {

	private final TallaServicio tallaServicio;

	public TallaControlador(TallaServicio tallaServicio) {
		this.tallaServicio = tallaServicio;
	}

	@GetMapping
	public ResponseEntity<?> listarTodos() {
		try {
			List<Talla> lista = tallaServicio.listarTodos();
			return ResponseEntity.ok(lista);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
		try {
			Optional<Talla> optional = tallaServicio.buscarPorId(id);
			if (optional.isPresent()) {
				return ResponseEntity.ok(optional.get());
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Talla no encontrada con id: " + id);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping
	public ResponseEntity<?> guardar(@RequestBody Talla talla) {
		try {
			Talla guardada = tallaServicio.guardar(talla);
			return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Talla talla) {
		try {
			Talla actualizada = tallaServicio.actualizar(id, talla);
			return ResponseEntity.ok(actualizada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Integer id) {
		try {
			tallaServicio.eliminar(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}