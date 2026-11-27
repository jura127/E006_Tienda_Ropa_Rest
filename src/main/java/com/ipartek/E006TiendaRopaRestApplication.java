package com.ipartek;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class E006TiendaRopaRestApplication {

	public static void main(String[] args) {
		cargarEnv();
		crearBaseDatosSiNoExiste();
		SpringApplication.run(E006TiendaRopaRestApplication.class, args);
	}

	private static void cargarEnv() {
		try {
			Path envPath = Path.of(".env");
			if (Files.exists(envPath)) {
				List<String> lineas = Files.readAllLines(envPath);
				for (String linea : lineas) {
					String limpia = linea.trim();
					if (!limpia.isEmpty() && !limpia.startsWith("#") && limpia.contains("=")) {
						String[] partes = limpia.split("=", 2);
						String clave = partes[0].trim();
						String valor = partes[1].trim();

						if (valor.length() >= 2 && valor.startsWith("\"") && valor.endsWith("\"")) {
							valor = valor.substring(1, valor.length() - 1);
						} else if (valor.length() >= 2 && valor.startsWith("'") && valor.endsWith("'")) {
							valor = valor.substring(1, valor.length() - 1);
						}

						if (System.getProperty(clave) == null && System.getenv(clave) == null) {
							System.setProperty(clave, valor);
						}
					}
				}
			}
		} catch (Exception e) {
			System.err.println("No se pudo cargar el archivo .env: " + e.getMessage());
		}
	}

	private static void crearBaseDatosSiNoExiste() {
		String host = obtenerPropiedad("DB_HOST");
		String port = obtenerPropiedad("DB_PORT");
		String dbName = obtenerPropiedad("DB_NAME");
		String user = obtenerPropiedad("DB_USER");
		String password = obtenerPropiedad("DB_PASSWORD");

		if (host != null && port != null && dbName != null && user != null && password != null) {
			String urlServidor = "jdbc:mysql://" + host + ":" + port
					+ "/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Europe/Madrid";
			try (Connection conn = DriverManager.getConnection(urlServidor, user, password);
					Statement stmt = conn.createStatement()) {
				stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName
						+ "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
			} catch (Exception e) {
				System.err.println("No se pudo crear o verificar la base de datos: " + e.getMessage());
			}
		}
	}

	private static String obtenerPropiedad(String clave) {
		String valor = System.getProperty(clave);
		if (valor == null || valor.isBlank()) {
			valor = System.getenv(clave);
		}
		return valor;
	}
}