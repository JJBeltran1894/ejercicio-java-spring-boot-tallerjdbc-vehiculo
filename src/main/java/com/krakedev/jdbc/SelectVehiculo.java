package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SelectVehiculo {
	
	private static final Logger log = LogManager.getLogger(SelectVehiculo.class);

	public static void main(String[] args) {
		
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			con = Conexion.getConnection();
			String sql="""
					SELECT * FROM vehiculos
					""";
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				
				String placa = rs.getString("placa");
				String marca = rs.getString("marca");
				String modelo = rs.getString("modelo");
				int anio = rs.getInt("anio");
				double precio = rs.getDouble("precio");
				String color = rs.getString("color");
				boolean disponible = rs.getBoolean("disponible");
				int kilometraje = rs.getInt("kilometraje");
				
				log.info("\nVEHICULO \n Placa: "+placa
						+"\n Marca: "+marca
						+"\n Modelo: "+modelo
						+"\n Año: "+anio
						+"\n Precio: $"+precio
						+"\n Color: "+color
						+"\n Disponible: "+disponible
						+"\n Kilometraje: "+kilometraje
						+"\n- - -");
				System.out.println();
			}
		}catch (Exception e){
			log.error("Error al traer datos de Vehiculos:", e.getMessage());
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
	}


}
