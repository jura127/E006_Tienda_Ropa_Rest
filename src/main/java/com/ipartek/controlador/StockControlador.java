package com.ipartek.controlador;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.modelo.Stock;
import com.ipartek.servicio.StockServicio;

@RestController
@RequestMapping("/api/v1/stocks")
public class StockControlador {

	private final StockServicio stockServicio;

	public StockControlador(StockServicio stockServicio) {
		this.stockServicio = stockServicio;
	}

	@GetMapping("/prenda/{prendaId}")
	public ResponseEntity<?> listarPorPrenda(@PathVariable Integer prendaId) {
		try {
			List<Stock> lista = stockServicio.listarPorPrenda(prendaId);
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
			Optional<Stock> optional = stockServicio.buscarPorId(id);
			if (optional.isPresent()) {
				return ResponseEntity.ok(optional.get());
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Stock no encontrado con id: " + id);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping
	public ResponseEntity<?> guardar(@RequestBody Stock stock) {
		try {
			Stock guardado = stockServicio.guardar(stock);
			return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PatchMapping("/{id}/cantidad")
	public ResponseEntity<?> actualizarCantidad(@PathVariable Integer id, @RequestParam Integer cantidad) {
		try {
			Stock actualizado = stockServicio.actualizarCantidad(id, cantidad);
			return ResponseEntity.ok(actualizado);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizarCantidadPut(@PathVariable Integer id, @RequestBody Stock stock) {
		try {
			Integer cantidad;
			if (stock != null) {
				cantidad = stock.getCantidad();
			} else {
				cantidad = null;
			}
			Stock actualizado = stockServicio.actualizarCantidad(id, cantidad);
			return ResponseEntity.ok(actualizado);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Integer id) {
		try {
			stockServicio.eliminar(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}