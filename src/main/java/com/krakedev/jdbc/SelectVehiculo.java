package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.krakedev.entidades.Vehiculo;

public class SelectVehiculo {
	
	private static final Logger log = LogManager.getLogger(SelectVehiculo.class);
	

	public static ArrayList<Vehiculo> listar(){
		
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<Vehiculo> vehiculos = new ArrayList<Vehiculo>();
		try {
			con = Conexion.getConnection();
			String sql="""
					SELECT * FROM vehiculos
					""";
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				Vehiculo v = new Vehiculo();
				v.setPlaca(rs.getString("placa"));
				v.setMarca(rs.getString("marca"));
				v.setModelo(rs.getString("modelo"));
				v.setAnio(rs.getInt("anio"));
				v.setPrecio(rs.getDouble("precio"));
				v.setColor(rs.getString("color"));
				v.setDisponible(rs.getBoolean("disponible"));
				v.setKilometraje(rs.getInt("kilometraje"));
				vehiculos.add(v);
				log.info(v.toString()
						+"\n- - -");
			}
			log.info("Vehiculos listados exitosamente");
			return vehiculos;
			
		}catch (Exception e){
			log.error("Error al traer datos de Vehiculos:", e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Error al consultar listao de vehiculos");
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
	}
	
	public static Vehiculo buscarPorPlaca (String placa) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Vehiculo v = new Vehiculo();
		try {
			con = Conexion.getConnection();
			String sql="""
					SELECT * FROM vehiculos
					WHERE placa = ?
					""";
			
			ps = con.prepareStatement(sql);
			ps.setString(1,placa);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				v.setPlaca(rs.getString("placa"));
				v.setMarca(rs.getString("marca"));
				v.setModelo(rs.getString("modelo"));
				v.setAnio(rs.getInt("anio"));
				v.setPrecio(rs.getDouble("precio"));
				v.setColor(rs.getString("color"));
				v.setDisponible(rs.getBoolean("disponible"));
				v.setKilometraje(rs.getInt("kilometraje"));
				log.info(v.toString());	
			}
			log.info("Vehiculos encontrado");
			return v;
			
		}catch (Exception e){
			log.error("Error al traer datos de Vehiculos:", e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Error al consultar vehiculo");
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		listar();
	}


}
