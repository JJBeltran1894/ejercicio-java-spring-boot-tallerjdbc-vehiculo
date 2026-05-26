package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DeleteVehiculo {
	
	private static final Logger log = LogManager.getLogger(DeleteVehiculo.class);
	
	public static boolean eliminar(String placa) {
		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = Conexion.getConnection();
			String sql = """
					DELETE FROM vehiculos
					WHERE placa =?
					""";
			ps = con.prepareStatement(sql);
			ps.setString(1, placa);
			int filas = ps.executeUpdate();
			log.info("Vehiculos eliminadoss: " + filas);
			return filas>0 ? true : false; 
		} catch (SQLException e) {
			log.error("Error al eliminar:", e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Error al eliminar vehiculo");
			
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}
	public static void main(String[] args) {
		eliminar("PCB-5255");
	}

}
