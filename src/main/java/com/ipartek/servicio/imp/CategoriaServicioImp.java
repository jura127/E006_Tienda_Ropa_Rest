package com.ipartek.servicio.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.modelo.Categoria;
import com.ipartek.repositorio.CategoriaRepositorio;
import com.ipartek.servicio.CategoriaServicio;

@Service
@Transactional
public class CategoriaServicioImp implements CategoriaServicio {

	private final CategoriaRepositorio categoriaRepositorio;

	public CategoriaServicioImp(CategoriaRepositorio categoriaRepositorio) {
		this.categoriaRepositorio = categoriaRepositorio;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Categoria> listarTodos() {
		try {
			return categoriaRepositorio.findAll();
		} catch (Exception e) {
			throw new RuntimeException("Error al listar las categorías", e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Categoria> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return categoriaRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar la categoría con id: " + id, e);
		}
	}

	@Override
	public Categoria guardar(Categoria categoria) {
		try {
			if (categoria == null) {
				throw new RuntimeException("La categoría no puede ser nula");
			} else {
				categoria.setId(null);
				return categoriaRepositorio.save(categoria);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar la categoría", e);
		}
	}

	@Override
	public Categoria actualizar(Integer id, Categoria categoria) {
		try {
			Optional<Categoria> optional = categoriaRepositorio.findById(id);
			if (optional.isPresent()) {
				Categoria existente = optional.get();
				if (categoria != null && categoria.getNombre() != null) {
					existente.setNombre(categoria.getNombre());
				}
				return categoriaRepositorio.save(existente);
			} else {
				throw new RuntimeException("Categoría no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar la categoría con id: " + id, e);
		}
	}

	@Override
	public void eliminar(Integer id) {
		try {
			if (categoriaRepositorio.existsById(id)) {
				categoriaRepositorio.deleteById(id);
			} else {
				throw new RuntimeException("Categoría no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar la categoría con id: " + id, e);
		}
	}
}