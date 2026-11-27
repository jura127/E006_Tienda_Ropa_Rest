package com.ipartek.servicio.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.modelo.Foto;
import com.ipartek.modelo.Prenda;
import com.ipartek.repositorio.FotoRepositorio;
import com.ipartek.repositorio.PrendaRepositorio;
import com.ipartek.servicio.FotoServicio;

@Service
@Transactional
public class FotoServicioImp implements FotoServicio {

	private final FotoRepositorio fotoRepositorio;
	private final PrendaRepositorio prendaRepositorio;

	public FotoServicioImp(FotoRepositorio fotoRepositorio, PrendaRepositorio prendaRepositorio) {
		this.fotoRepositorio = fotoRepositorio;
		this.prendaRepositorio = prendaRepositorio;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Foto> listarPorPrenda(Integer prendaId) {
		try {
			Optional<Prenda> optional = prendaRepositorio.findById(prendaId);
			if (optional.isPresent()) {
				return optional.get().getFotos();
			} else {
				throw new RuntimeException("Prenda no encontrada con id: " + prendaId);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al listar las fotos de la prenda con id: " + prendaId, e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Foto> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return fotoRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar la foto con id: " + id, e);
		}
	}

	@Override
	public Foto guardar(Foto foto) {
		try {
			if (foto == null) {
				throw new RuntimeException("La foto no puede ser nula");
			}
			foto.setId(null);

			if (foto.getPrenda() == null || foto.getPrenda().getId() == null) {
				throw new RuntimeException("La prenda es obligatoria para guardar una foto");
			}

			Optional<Prenda> prendaOpt = prendaRepositorio.findById(foto.getPrenda().getId());
			if (!prendaOpt.isPresent()) {
				throw new RuntimeException("Prenda no encontrada con id: " + foto.getPrenda().getId());
			}

			Prenda prenda = prendaOpt.get();
			if (prenda.getFotos() != null && prenda.getFotos().size() >= 6) {
				throw new RuntimeException("La prenda ya tiene el máximo de 6 fotos permitidas");
			}

			foto.setPrenda(prenda);
			if (foto.getOrden() == null) {
				int ordenDefecto;
				if (prenda.getFotos() != null) {
					ordenDefecto = prenda.getFotos().size() + 1;
				} else {
					ordenDefecto = 1;
				}
				foto.setOrden(ordenDefecto);
			}

			return fotoRepositorio.save(foto);
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar la foto", e);
		}
	}

	@Override
	public Foto actualizar(Integer id, Foto foto) {
		try {
			Optional<Foto> optional = fotoRepositorio.findById(id);
			if (optional.isPresent()) {
				Foto existente = optional.get();
				if (foto != null) {
					existente.setUrl(foto.getUrl());
					if (foto.getOrden() != null) {
						existente.setOrden(foto.getOrden());
					}
				}
				return fotoRepositorio.save(existente);
			} else {
				throw new RuntimeException("Foto no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar la foto con id: " + id, e);
		}
	}

	@Override
	public void eliminar(Integer id) {
		try {
			Optional<Foto> optional = fotoRepositorio.findById(id);
			if (optional.isPresent()) {
				Foto foto = optional.get();
				Prenda prenda = foto.getPrenda();
				if (prenda != null && prenda.getFotos() != null && prenda.getFotos().size() <= 1) {
					throw new RuntimeException("No se puede eliminar la foto: la prenda debe tener al menos 1 foto");
				}
				fotoRepositorio.delete(foto);
			} else {
				throw new RuntimeException("Foto no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar la foto con id: " + id, e);
		}
	}
}