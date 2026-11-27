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

import com.ipartek.modelo.Foto;
import com.ipartek.servicio.FotoServicio;

@RestController
@RequestMapping("/api/v1/fotos")
public class FotoControlador {

	private final FotoServicio fotoServicio;

	public FotoControlador(FotoServicio fotoServicio) {
		this.fotoServicio = fotoServicio;
	}

	@GetMapping("/prenda/{prendaId}")
	public ResponseEntity<?> listarPorPrenda(@PathVariable Integer prendaId) {
		try {
			List<Foto> lista = fotoServicio.listarPorPrenda(prendaId);
			return ResponseEntity.ok(lista);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
		try {
			Optional<Foto> optional = fotoServicio.buscarPorId(id);
			if (optional.isPresent()) {
				return ResponseEntity.ok(optional.get());
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Foto no encontrada con id: " + id);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping
	public ResponseEntity<?> guardar(@RequestBody Foto foto) {
		try {
			Foto guardada = fotoServicio.guardar(foto);
			return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Foto foto) {
		try {
			Foto actualizada = fotoServicio.actualizar(id, foto);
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
			fotoServicio.eliminar(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}