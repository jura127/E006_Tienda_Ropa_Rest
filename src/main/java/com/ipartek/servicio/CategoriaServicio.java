package com.ipartek.servicio;

import java.util.List;
import java.util.Optional;

import com.ipartek.modelo.Categoria;

public interface CategoriaServicio {

	public List<Categoria> listarTodos();
	public Optional<Categoria> buscarPorId(Integer id);
	public Categoria guardar(Categoria categoria);
	public Categoria actualizar(Integer id, Categoria categoria);
	public void eliminar(Integer id);
}
