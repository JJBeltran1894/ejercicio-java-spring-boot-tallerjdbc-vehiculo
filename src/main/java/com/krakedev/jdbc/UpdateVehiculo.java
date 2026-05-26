package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.krakedev.entidades.Vehiculo;

public class UpdateVehiculo {
	
	private static final Logger log = LogManager.getLogger(UpdateVehiculo.class);

	public static boolean actualizar(String placa, Vehiculo vehiculo) {
		Connection con = null;
		PreparedStatement ps = null;
		
		
		try{
			con = Conexion.getConnection();
			String sql = """
				UPDATE vehiculos SET marca=?, modelo=?, anio=?, precio=?, color=?, disponible=?, kilometraje=?
				WHERE placa=?
				""";
			ps = con.prepareStatement(sql);

			ps.setString(1,vehiculo.getMarca());
			ps.setString(2,vehiculo.getModelo());
			ps.setInt(3,vehiculo.getAnio());
			ps.setDouble(4,vehiculo.getPrecio());
			ps.setString(5,vehiculo.getColor());
			ps.setBoolean(6,vehiculo.isDisponible());
			ps.setInt(7,vehiculo.getKilometraje());
			ps.setString(8,placa);
	
			int filas = ps.executeUpdate();
			log.info("Vehiculos modificados: " + filas);
			return filas>0 ? true : false;
		}catch(	Exception e){
			log.error("Error al actualizar los datos:", e.getMessage());
			throw new RuntimeException("Error al actualizar vehiculo");
		}finally{
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	public static void main(String[] args) {
		
	}
}

