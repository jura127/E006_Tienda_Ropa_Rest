package com.ipartek.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = { "genero", "categoria", "stocks", "fotos" })
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Table(name = "prendas")
public class Prenda {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@EqualsAndHashCode.Include
	private Integer id;

	@Column(nullable = false, length = 150)
	private String nombre;

	@Column(columnDefinition = "TEXT")
	private String descripcion;

	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal precio;

	@Column(name = "fecha_salida", nullable = false, updatable = false)
	private LocalDate fechaSalida;

	@Column(nullable = false)
	private Integer visitas = 0;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "genero_id", nullable = false)
	private Genero genero;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "categoria_id", nullable = false)
	private Categoria categoria;

	@OneToMany(mappedBy = "prenda", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference("prenda-stocks")
	private List<Stock> stocks = new ArrayList<>();

	@OneToMany(mappedBy = "prenda", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("orden ASC")
	@JsonManagedReference("prenda-fotos")
	private List<Foto> fotos = new ArrayList<>();

	@PrePersist
	protected void onCreate() {
		if (fechaSalida == null) {
			fechaSalida = LocalDate.now();
		}
		if (visitas == null) {
			visitas = 0;
		}
	}
}