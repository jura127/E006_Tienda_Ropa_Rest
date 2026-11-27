package com.ipartek.servicio;

import com.ipartek.modelo.Stock;
import java.util.List;
import java.util.Optional;

public interface StockServicio {
    public List<Stock> listarPorPrenda(Integer prendaId);
    public Optional<Stock> buscarPorId(Integer id);
    public Stock guardar(Stock stock);
    public Stock actualizarCantidad(Integer id, Integer cantidad);
    public void eliminar(Integer id);
}