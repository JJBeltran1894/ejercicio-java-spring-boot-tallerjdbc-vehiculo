package com.krakedev.services;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.krakedev.entidades.Vehiculo;
import com.krakedev.jdbc.DeleteVehiculo;
import com.krakedev.jdbc.InsertVehiculo;
import com.krakedev.jdbc.SelectVehiculo;
import com.krakedev.jdbc.UpdateVehiculo;

@Service
public class VehiculoService {
	
	public boolean insertar(Vehiculo vehiculo) {
		return InsertVehiculo.insertar(vehiculo);
	}
	
	public ArrayList<Vehiculo> listar(){
		return SelectVehiculo.listar();
	}
	
	public Vehiculo buscarPorPlaca(String placa) {
		return SelectVehiculo.buscarPorPlaca(placa);
	}
	
	public boolean actualizar(String placa, Vehiculo vehiculo) {
		return UpdateVehiculo.actualizar(placa, vehiculo);
	}
	
	public boolean eliminar(String placa) {
		return DeleteVehiculo.eliminar(placa);
	}
}
