package com.ipartek.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.ipartek.modelo.Prenda;

public interface PrendaRepositorio extends JpaRepository<Prenda, Integer>, JpaSpecificationExecutor<Prenda>{

}
