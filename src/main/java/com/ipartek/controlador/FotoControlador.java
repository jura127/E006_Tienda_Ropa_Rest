package com.ipartek.controlador;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ipartek.modelo.Foto;
import com.ipartek.modelo.Prenda;
import com.ipartek.repositorio.PrendaRepositorio;
import com.ipartek.servicio.FotoServicio;

@RestController
@RequestMapping("/api/v1/fotos")
public class FotoControlador {

	private final FotoServicio fotoServicio;
	private final PrendaRepositorio prendaRepositorio;

	@Value("${app.upload.dir:./uploads/prendas}")
	private String uploadDir;

	public FotoControlador(FotoServicio fotoServicio, PrendaRepositorio prendaRepositorio) {
		this.fotoServicio = fotoServicio;
		this.prendaRepositorio = prendaRepositorio;
	}

	@PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> subirArchivo(
			@RequestParam("archivo") MultipartFile archivo,
			@RequestParam("prendaId") Integer prendaId,
			@RequestParam(value = "orden", defaultValue = "1") Integer orden) {
		try {
			if (archivo == null || archivo.isEmpty()) {
				return ResponseEntity.badRequest().body("Debes enviar un archivo de imagen.");
			}

			String contentType = archivo.getContentType();
			if (contentType == null || !contentType.startsWith("image/")) {
				return ResponseEntity.badRequest().body("El archivo debe ser una imagen.");
			}

			Prenda prenda = prendaRepositorio.findById(prendaId)
					.orElseThrow(() -> new RuntimeException("Prenda no encontrada con id: " + prendaId));

			Path carpeta = Paths.get(uploadDir).toAbsolutePath().normalize();
			Files.createDirectories(carpeta);

			String original = StringUtils.cleanPath(
					archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "foto.jpg");
			String extension = "";
			int punto = original.lastIndexOf('.');
			if (punto >= 0) {
				extension = original.substring(punto);
			}
			String nombreArchivo = UUID.randomUUID() + extension;

			Path destino = carpeta.resolve(nombreArchivo);
			Files.copy(archivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

			Foto foto = new Foto();
			foto.setPrenda(prenda);
			foto.setUrl(nombreArchivo);
			foto.setOrden(orden != null && orden > 0 ? orden : 1);

			Foto guardada = fotoServicio.guardar(foto);
			return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error al guardar la imagen en disco: " + e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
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