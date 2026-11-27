package com.ipartek.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ipartek.modelo.Stock;

public interface StockRepositorio extends JpaRepository<Stock, Integer>{

}
