package com.ipartek.servicio;

import java.util.List;
import java.util.Optional;

import com.ipartek.modelo.Foto;

public interface FotoServicio {

	public List<Foto> listarPorPrenda(Integer prendaId);
	public Optional<Foto> buscarPorId(Integer id);
	public Foto guardar(Foto foto);
	public Foto actualizar(Integer id, Foto foto);
	public void eliminar(Integer id);
}
