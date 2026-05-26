package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.krakedev.entidades.Vehiculo;


public class InsertVehiculo {
	private static final Logger log = LogManager.getLogger(InsertVehiculo.class);
	
	public static boolean insertar(Vehiculo vehiculo) {
		
		Connection con = null;
		PreparedStatement ps;
		String sql = """
				INSERT INTO vehiculos(placa, marca, modelo, anio, precio, color, disponible, kilometraje)
				VALUES (?,?,?,?,?,?,?,?)
				""";
		
		try {
			con = Conexion.getConnection();
			ps = con.prepareStatement(sql);
			ps.setString(1,vehiculo.getPlaca());
			ps.setString(2,vehiculo.getMarca());
			ps.setString(3,vehiculo.getModelo());
			ps.setInt(4,vehiculo.getAnio());
			ps.setDouble(5,vehiculo.getPrecio());
			ps.setString(6,vehiculo.getColor());
			ps.setBoolean(7,vehiculo.isDisponible());
			ps.setInt(8,vehiculo.getKilometraje());
			
			int filas = ps.executeUpdate();
			log.info("Vehiculos insertados: "+filas);
			
			return filas>0 ? true : false;
		} catch (SQLException e) {
			log.error("Error de conexión: "+ e.getMessage());
			//throw new RuntimeException("Error al insertar vehiculo");
			return false;
		} finally {
			try {
				con.close();
				log.info("Conexion Cerrada");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		Vehiculo vehiculo = new Vehiculo("PCB-2588","FIAT","UNO",1997,1550.00,"BLANCO",true,123187);
		insertar(vehiculo);
	}
}


