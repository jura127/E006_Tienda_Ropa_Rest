package com.ipartek.servicio.imp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.modelo.Categoria;
import com.ipartek.modelo.Foto;
import com.ipartek.modelo.Genero;
import com.ipartek.modelo.Prenda;
import com.ipartek.modelo.Stock;
import com.ipartek.modelo.Talla;
import com.ipartek.repositorio.CategoriaRepositorio;
import com.ipartek.repositorio.GeneroRepositorio;
import com.ipartek.repositorio.PrendaRepositorio;
import com.ipartek.repositorio.TallaRepositorio;
import com.ipartek.servicio.PrendaServicio;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

@Service
@Transactional
public class PrendaServicioImp implements PrendaServicio {

	private final PrendaRepositorio prendaRepositorio;
	private final GeneroRepositorio generoRepositorio;
	private final CategoriaRepositorio categoriaRepositorio;
	private final TallaRepositorio tallaRepositorio;

	public PrendaServicioImp(
			PrendaRepositorio prendaRepositorio,
			GeneroRepositorio generoRepositorio,
			CategoriaRepositorio categoriaRepositorio,
			TallaRepositorio tallaRepositorio
	) {
		this.prendaRepositorio = prendaRepositorio;
		this.generoRepositorio = generoRepositorio;
		this.categoriaRepositorio = categoriaRepositorio;
		this.tallaRepositorio = tallaRepositorio;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Prenda> listarTodas() {
		try {
			return prendaRepositorio.findAll();
		} catch (Exception e) {
			throw new RuntimeException("Error al listar las prendas", e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Prenda> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return prendaRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar la prenda con id: " + id, e);
		}
	}

	@Override
	public Prenda buscarPorIdYSumarVisita(Integer id) {
		try {
			Optional<Prenda> optional = prendaRepositorio.findById(id);
			if (optional.isPresent()) {
				Prenda prenda = optional.get();
				int visitasActuales;
				if (prenda.getVisitas() != null) {
					visitasActuales = prenda.getVisitas();
				} else {
					visitasActuales = 0;
				}
				prenda.setVisitas(visitasActuales + 1);
				return prendaRepositorio.save(prenda);
			} else {
				throw new RuntimeException("Prenda no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al sumar visita a la prenda con id: " + id, e);
		}
	}

	@Override
	public Prenda guardar(Prenda prenda) {
		try {
			if (prenda == null) {
				throw new RuntimeException("La prenda no puede ser nula");
			} else {
				validarCantidadFotos(prenda.getFotos());
				prenda.setId(null);
				vincularRelaciones(prenda);
				if (prenda.getVisitas() == null) {
					prenda.setVisitas(0);
				}
				return prendaRepositorio.save(prenda);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar la prenda", e);
		}
	}

	@Override
	public Prenda actualizar(Integer id, Prenda prenda) {
		try {
			Optional<Prenda> optional = prendaRepositorio.findById(id);
			if (optional.isPresent()) {
				Prenda existente = optional.get();
				if (prenda != null) {
					if (prenda.getFotos() != null) {
						validarCantidadFotos(prenda.getFotos());
					}
					existente.setNombre(prenda.getNombre());
					existente.setDescripcion(prenda.getDescripcion());
					existente.setPrecio(prenda.getPrecio());
					if (prenda.getVisitas() != null) {
						existente.setVisitas(prenda.getVisitas());
					}
					prenda.setId(existente.getId());
					vincularRelaciones(prenda);
					existente.setGenero(prenda.getGenero());
					existente.setCategoria(prenda.getCategoria());

					existente.getStocks().clear();
					if (prenda.getStocks() != null) {
						existente.getStocks().addAll(prenda.getStocks());
					}

					if (prenda.getFotos() != null) {
						existente.getFotos().clear();
						existente.getFotos().addAll(prenda.getFotos());
					}
				}
				return prendaRepositorio.save(existente);
			} else {
				throw new RuntimeException("Prenda no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar la prenda con id: " + id, e);
		}
	}

	@Override
	public void eliminar(Integer id) {
		try {
			if (prendaRepositorio.existsById(id)) {
				prendaRepositorio.deleteById(id);
			} else {
				throw new RuntimeException("Prenda no encontrada con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar la prenda con id: " + id, e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<Prenda> filtrarYOrdenar(
			Integer generoId,
			Integer categoriaId,
			Integer tallaId,
			String texto,
			BigDecimal precioMin,
			BigDecimal precioMax,
			Boolean soloConStock,
			String ordenarPor,
			String direccion
	) {
		try {
			Specification<Prenda> spec = (root, query, cb) -> {
				List<Predicate> predicados = new ArrayList<>();

				if (generoId != null) {
					predicados.add(cb.equal(root.get("genero").get("id"), generoId));
				}
				if (categoriaId != null) {
					predicados.add(cb.equal(root.get("categoria").get("id"), categoriaId));
				}
				if (texto != null && !texto.isBlank()) {
					String patron = "%" + texto.trim().toLowerCase() + "%";
					Predicate enNombre = cb.like(cb.lower(root.get("nombre")), patron);
					Predicate enDescripcion = cb.like(cb.lower(root.get("descripcion")), patron);
					predicados.add(cb.or(enNombre, enDescripcion));
				}
				if (precioMin != null) {
					predicados.add(cb.greaterThanOrEqualTo(root.get("precio"), precioMin));
				}
				if (precioMax != null) {
					predicados.add(cb.lessThanOrEqualTo(root.get("precio"), precioMax));
				}
				if (tallaId != null || Boolean.TRUE.equals(soloConStock)) {
					Join<Prenda, Stock> stockJoin = root.join("stocks", JoinType.INNER);
					if (query != null) {
						query.distinct(true);
					}
					if (tallaId != null) {
						predicados.add(cb.equal(stockJoin.get("talla").get("id"), tallaId));
					}
					if (Boolean.TRUE.equals(soloConStock)) {
						predicados.add(cb.greaterThan(stockJoin.get("cantidad"), 0));
					}
				}

				return cb.and(predicados.toArray(new Predicate[0]));
			};

			String campoOrden = resolverCampoOrden(ordenarPor);
			Sort.Direction dir;
			if ("desc".equalsIgnoreCase(direccion)) {
				dir = Sort.Direction.DESC;
			} else {
				dir = Sort.Direction.ASC;
			}

			return prendaRepositorio.findAll(spec, Sort.by(dir, campoOrden));
		} catch (Exception e) {
			throw new RuntimeException("Error al filtrar y ordenar prendas", e);
		}
	}

	private void validarCantidadFotos(List<Foto> fotos) {
		if (fotos == null || fotos.isEmpty()) {
			throw new RuntimeException("La prenda debe tener al menos 1 foto");
		}
		if (fotos.size() > 6) {
			throw new RuntimeException("La prenda no puede tener más de 6 fotos");
		}
	}

	private void vincularRelaciones(Prenda prenda) {
		if (prenda.getGenero() != null && prenda.getGenero().getId() != null) {
			Optional<Genero> generoOpt = generoRepositorio.findById(prenda.getGenero().getId());
			if (generoOpt.isPresent()) {
				prenda.setGenero(generoOpt.get());
			} else {
				throw new RuntimeException("Género no encontrado con id: " + prenda.getGenero().getId());
			}
		}

		if (prenda.getCategoria() != null && prenda.getCategoria().getId() != null) {
			Optional<Categoria> categoriaOpt = categoriaRepositorio.findById(prenda.getCategoria().getId());
			if (categoriaOpt.isPresent()) {
				prenda.setCategoria(categoriaOpt.get());
			} else {
				throw new RuntimeException("Categoría no encontrada con id: " + prenda.getCategoria().getId());
			}
		}

		if (prenda.getStocks() != null) {
			for (Stock stock : prenda.getStocks()) {
				stock.setPrenda(prenda);
				if (stock.getTalla() != null && stock.getTalla().getId() != null) {
					Optional<Talla> tallaOpt = tallaRepositorio.findById(stock.getTalla().getId());
					if (tallaOpt.isPresent()) {
						stock.setTalla(tallaOpt.get());
					} else {
						throw new RuntimeException("Talla no encontrada con id: " + stock.getTalla().getId());
					}
				}
				if (stock.getCantidad() == null) {
					stock.setCantidad(0);
				}
			}
		}

		if (prenda.getFotos() != null) {
			int ordenDefecto = 1;
			for (Foto foto : prenda.getFotos()) {
				foto.setPrenda(prenda);
				if (foto.getOrden() == null) {
					foto.setOrden(ordenDefecto);
				}
				ordenDefecto++;
			}
		}
	}

	private String resolverCampoOrden(String ordenarPor) {
		if (ordenarPor == null) {
			return "id";
		} else if ("precio".equalsIgnoreCase(ordenarPor)) {
			return "precio";
		} else if ("visitas".equalsIgnoreCase(ordenarPor)) {
			return "visitas";
		} else if ("fecha".equalsIgnoreCase(ordenarPor)
				|| "fechasalida".equalsIgnoreCase(ordenarPor)
				|| "fecha_salida".equalsIgnoreCase(ordenarPor)) {
			return "fechaSalida";
		} else if ("nombre".equalsIgnoreCase(ordenarPor)) {
			return "nombre";
		} else {
			return "id";
		}
	}
}