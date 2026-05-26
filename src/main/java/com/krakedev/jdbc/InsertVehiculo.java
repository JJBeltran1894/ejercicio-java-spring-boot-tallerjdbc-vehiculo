package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class InsertVehiculo {
	private static final Logger log = LogManager.getLogger(InsertVehiculo.class);
	
	public static void main(String[] args) {
		
		Connection con = null;
		PreparedStatement ps;
		String sql = """
				INSERT INTO vehiculos(placa, marca, modelo, anio, precio, color, disponible, kilometraje)
				VALUES (?,?,?,?,?,?,?,?)
				""";
		
		try {
			con = Conexion.getConnection();
			ps = con.prepareStatement(sql);
			ps.setString(1,"PCB-2588");
			ps.setString(2,"FIAT");
			ps.setString(3,"UNO");
			ps.setInt(4,1997);
			ps.setDouble(5,1550.00);
			ps.setString(6,"BLANCO");
			ps.setBoolean(7,true);
			ps.setInt(8,123187);
			
			int filas = ps.executeUpdate();
			log.info("Vehiculos insertados: "+filas);
		} catch (SQLException e) {
			log.error("Error de conexión: "+ e.getMessage());
		} finally {
			try {
				con.close();
				log.info("Conexion Cerrada");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}


