package com.ipartek.servicio.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.modelo.Talla;
import com.ipartek.repositorio.TallaRepositorio;
import com.ipartek.servicio.TallaServicio;

@Service
@Transactional
public class TallaServicioImp implements TallaServicio {

	private final TallaRepositorio tallaRepositorio;

	public TallaServicioImp(TallaRepositorio tallaRepositorio) {
		this.tallaRepositorio = tallaRepositorio;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Talla> listarTodos() {
		try {
			return tallaRepositorio.findAll();
		} catch (Exception e) {
			throw new RuntimeException("Error al listar las tallas", e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Talla> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return tallaRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar la talla con id: " + id, e);
		}
	}

	@Override
	public Talla guardar(Talla talla) {
		try {
			if (talla == null) {
				throw new RuntimeException("La talla no puede ser nula");
			} else {
				talla.setId(null);
				return tallaRepositorio.save(talla);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar la talla", e);
		}
	}

	@Override
	public Talla actualizar(Integer id, Talla talla) {
		try {
			Optional<Talla> optional = tallaRepositorio.findById(id);
			if (optional.isPresent()) {
				Talla existente = optional.get();
				if (talla != null && talla.getNombre() != null) {
					existente.setNombre(talla.getNombre());
				}
				return tallaRepositorio.save(existente);
			} else {
				throw new RuntimeException("Talla no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar la talla con id: " + id, e);
		}
	}

	@Override
	public void eliminar(Integer id) {
		try {
			if (tallaRepositorio.existsById(id)) {
				tallaRepositorio.deleteById(id);
			} else {
				throw new RuntimeException("Talla no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar la talla con id: " + id, e);
		}
	}
}