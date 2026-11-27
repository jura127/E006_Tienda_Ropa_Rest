package com.ipartek.controlador;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.modelo.Prenda;
import com.ipartek.servicio.PrendaServicio;

@RestController
@RequestMapping("/api/v1/prendas")
public class PrendaControlador {

	private final PrendaServicio prendaServicio;

	public PrendaControlador(PrendaServicio prendaServicio) {
		this.prendaServicio = prendaServicio;
	}

	@GetMapping
	public ResponseEntity<?> listarTodas() {
		try {
			List<Prenda> lista = prendaServicio.listarTodas();
			return ResponseEntity.ok(lista);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping({ "/buscar", "/filtrar" })
	public ResponseEntity<?> filtrarYOrdenar(
			@RequestParam(required = false) Integer generoId,
			@RequestParam(required = false) Integer categoriaId,
			@RequestParam(required = false) Integer tallaId,
			@RequestParam(required = false) String texto,
			@RequestParam(required = false) BigDecimal precioMin,
			@RequestParam(required = false) BigDecimal precioMax,
			@RequestParam(required = false) Boolean soloConStock,
			@RequestParam(required = false) String ordenarPor,
			@RequestParam(required = false) String direccion
	) {
		try {
			List<Prenda> resultado = prendaServicio.filtrarYOrdenar(
					generoId,
					categoriaId,
					tallaId,
					texto,
					precioMin,
					precioMax,
					soloConStock,
					ordenarPor,
					direccion
			);
			return ResponseEntity.ok(resultado);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
		try {
			Optional<Prenda> optional = prendaServicio.buscarPorId(id);
			if (optional.isPresent()) {
				return ResponseEntity.ok(optional.get());
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Prenda no encontrada con id: " + id);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@RequestMapping(value = "/{id}/visita", method = { RequestMethod.PATCH, RequestMethod.POST })
	public ResponseEntity<?> sumarVisita(@PathVariable Integer id) {
		try {
			Prenda actualizada = prendaServicio.buscarPorIdYSumarVisita(id);
			return ResponseEntity.ok(actualizada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping
	public ResponseEntity<?> guardar(@RequestBody Prenda prenda) {
		try {
			Prenda guardada = prendaServicio.guardar(prenda);
			return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Prenda prenda) {
		try {
			Prenda actualizada = prendaServicio.actualizar(id, prenda);
			return ResponseEntity.ok(actualizada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Integer id) {
		try {
			prendaServicio.eliminar(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}