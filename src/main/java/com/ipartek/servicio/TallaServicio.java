package com.ipartek.servicio;

import java.util.List;
import java.util.Optional;

import com.ipartek.modelo.Talla;

public interface TallaServicio {

	public List<Talla> listarTodos();
	public Optional<Talla> buscarPorId(Integer id);
	public Talla guardar(Talla talla);
    public Talla actualizar(Integer id, Talla talla);
    public void eliminar(Integer id);
}
