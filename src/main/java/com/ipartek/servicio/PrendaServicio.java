package com.ipartek.servicio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.ipartek.modelo.Prenda;

public interface PrendaServicio {

	public List<Prenda> listarTodas();
    public Optional<Prenda> buscarPorId(Integer id);
    public Prenda buscarPorIdYSumarVisita(Integer id);
    public Prenda guardar(Prenda prenda);
    public Prenda actualizar(Integer id, Prenda prenda);
    public void eliminar(Integer id);
    
    List<Prenda> filtrarYOrdenar(
    		Integer generoId,
    		Integer categoriaId,
    		Integer tallaId,
    		String texto,
    		BigDecimal precioMin,
    		BigDecimal precioMax,
            Boolean soloConStock,
            String ordenarPor,
            String direccion
    		);
    
}
