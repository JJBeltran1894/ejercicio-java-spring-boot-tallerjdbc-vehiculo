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
				INSERT INTO vehiculos(placa, marca, modelo, anio, precio, color, disponible)
				VALUES (?,?,?,?,?,?,?)
				""";
		
		try {
			con = Conexion.getConnection();
			ps = con.prepareStatement(sql);
			ps.setString(1,"PCB-2568");
			ps.setString(2,"CHEVROLET");
			ps.setString(3,"ONIX");
			ps.setInt(4,2025);
			ps.setDouble(5,16749.99);
			ps.setString(6,"PLATEADO");
			ps.setBoolean(7,true);
			
			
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


