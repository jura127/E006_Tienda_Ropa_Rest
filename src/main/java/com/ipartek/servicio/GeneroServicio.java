package com.ipartek.servicio;

import java.util.List;
import java.util.Optional;

import com.ipartek.modelo.Genero;

public interface GeneroServicio {

	public List<Genero> listarTodos();
	public Optional<Genero> buscarPorId(Integer id);
	public Genero guardar(Genero genero);
	public Genero actualizar(Integer id, Genero genero);
	public void eliminar(Integer id);
}
