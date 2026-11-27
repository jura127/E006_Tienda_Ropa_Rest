package com.ipartek.servicio.imp;

import java.util.List;
import java.util.Optional;




import org.springframework.stereotype.Service;

import com.ipartek.modelo.Genero;
import com.ipartek.repositorio.GeneroRepositorio;
import com.ipartek.servicio.GeneroServicio;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class GeneroServicioImp implements GeneroServicio{

	
	private final GeneroRepositorio generoRepositorio;
	
	public GeneroServicioImp(GeneroRepositorio generoRepositorio) {
		this.generoRepositorio = generoRepositorio;
	}
	
	@Override
	public List<Genero> listarTodos() {
		try {
			 return generoRepositorio.findAll();
		} catch (Exception e) {
			throw new RuntimeException("Error al listar los generos", e);
		}

	}

	@Override
	public Optional<Genero> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return generoRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar el género con id: " + id, e);
		}
		
	}

	@Override
	public Genero guardar(Genero genero) {
		try {
			if (genero == null) {
				throw new RuntimeException("El género no puede ser nulo");
			} else {
				genero.setId(null);
				return generoRepositorio.save(genero);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar el género", e);
		}
	}
	

	@Override
	public Genero actualizar(Integer id, Genero genero) {
		try {
			Optional<Genero> optional = generoRepositorio.findById(id);
			if (optional.isPresent()) {
				Genero existente = optional.get();
				if (genero != null && genero.getNombre() != null) {
					existente.setNombre(genero.getNombre());
				}
				return generoRepositorio.save(existente);
			} else {
				throw new RuntimeException("Género no encontrado con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar el género con id: " + id, e);
		}
	}
	

	@Override
	public void eliminar(Integer id) {
		try {
			if (generoRepositorio.existsById(id)) {
				generoRepositorio.deleteById(id);
			} else {
				throw new RuntimeException("Género no encontrado con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar el género con id: " + id, e);
		}
	}
		
	}


