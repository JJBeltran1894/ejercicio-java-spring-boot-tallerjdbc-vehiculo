package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UpdateVehiculo {
	
	private static final Logger log = LogManager.getLogger(UpdateVehiculo.class);

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;

		
		try{
			con = Conexion.getConnection();
			String sql = """
				UPDATE vehiculos SET marca=?, modelo=?, anio=?, precio=?, color=?, disponible=?
				WHERE placa=?
				""";
			ps = con.prepareStatement(sql);

			ps.setString(1,"CHEVROLET");
			ps.setString(2,"CAVALIER");
			ps.setInt(3,2024);
			ps.setDouble(4,18889.99);
			ps.setString(5,"ROJO");
			ps.setBoolean(6,true);
			ps.setString(7,"PCB-2568");
	
			int filas = ps.executeUpdate();
			log.info("Vehiculos modificados: " + filas);
		}catch(	Exception e){
			log.error("Error al actualizar los datos:", e.getMessage());
		}finally{
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}

