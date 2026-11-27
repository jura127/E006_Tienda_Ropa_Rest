package com.ipartek.repositorio;

import com.ipartek.modelo.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneroRepositorio extends JpaRepository<Genero, Integer> {
}