package com.ipartek.servicio.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.modelo.Prenda;
import com.ipartek.modelo.Stock;
import com.ipartek.modelo.Talla;
import com.ipartek.repositorio.PrendaRepositorio;
import com.ipartek.repositorio.StockRepositorio;
import com.ipartek.repositorio.TallaRepositorio;
import com.ipartek.servicio.StockServicio;

@Service
@Transactional
public class StockServicioImp implements StockServicio {

	private final StockRepositorio stockRepositorio;
	private final PrendaRepositorio prendaRepositorio;
	private final TallaRepositorio tallaRepositorio;

	public StockServicioImp(
			StockRepositorio stockRepositorio,
			PrendaRepositorio prendaRepositorio,
			TallaRepositorio tallaRepositorio
	) {
		this.stockRepositorio = stockRepositorio;
		this.prendaRepositorio = prendaRepositorio;
		this.tallaRepositorio = tallaRepositorio;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Stock> listarPorPrenda(Integer prendaId) {
		try {
			Optional<Prenda> optional = prendaRepositorio.findById(prendaId);
			if (optional.isPresent()) {
				return optional.get().getStocks();
			} else {
				throw new RuntimeException("Prenda no encontrada con id: " + prendaId);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al listar el stock de la prenda con id: " + prendaId, e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Stock> buscarPorId(Integer id) {
		try {
			if (id == null) {
				return Optional.empty();
			} else {
				return stockRepositorio.findById(id);
			}
		} catch (Exception e) {
			throw new RuntimeException("Error al buscar el stock con id: " + id, e);
		}
	}

	@Override
	public Stock guardar(Stock stock) {
		try {
			if (stock == null) {
				throw new RuntimeException("El stock no puede ser nulo");
			}
			stock.setId(null);

			if (stock.getPrenda() == null || stock.getPrenda().getId() == null) {
				throw new RuntimeException("La prenda es obligatoria para registrar stock");
			}
			if (stock.getTalla() == null || stock.getTalla().getId() == null) {
				throw new RuntimeException("La talla es obligatoria para registrar stock");
			}

			Optional<Prenda> prendaOpt = prendaRepositorio.findById(stock.getPrenda().getId());
			if (!prendaOpt.isPresent()) {
				throw new RuntimeException("Prenda no encontrada con id: " + stock.getPrenda().getId());
			}

			Optional<Talla> tallaOpt = tallaRepositorio.findById(stock.getTalla().getId());
			if (!tallaOpt.isPresent()) {
				throw new RuntimeException("Talla no encontrada con id: " + stock.getTalla().getId());
			}

			stock.setPrenda(prendaOpt.get());
			stock.setTalla(tallaOpt.get());
			if (stock.getCantidad() == null) {
				stock.setCantidad(0);
			}

			return stockRepositorio.save(stock);
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar el stock", e);
		}
	}

	@Override
	public Stock actualizarCantidad(Integer id, Integer cantidad) {
		try {
			Optional<Stock> optional = stockRepositorio.findById(id);
			if (optional.isPresent()) {
				Stock stock = optional.get();
				if (cantidad != null) {
					stock.setCantidad(cantidad);
				} else {
					stock.setCantidad(0);
				}
				return stockRepositorio.save(stock);
			} else {
				throw new RuntimeException("Stock no encontrado con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar la cantidad de stock con id: " + id, e);
		}
	}

	@Override
	public void eliminar(Integer id) {
		try {
			if (stockRepositorio.existsById(id)) {
				stockRepositorio.deleteById(id);
			} else {
				throw new RuntimeException("Stock no encontrado con id: " + id);
			}
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("Error al eliminar el stock con id: " + id, e);
		}
	}
}