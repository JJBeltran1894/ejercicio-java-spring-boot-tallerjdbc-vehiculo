package com.krakedev.controller;

import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.entidades.Vehiculo;
import com.krakedev.jdbc.SelectVehiculo;
import com.krakedev.services.VehiculoService;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {
	
	private static final Logger log = LogManager.getLogger(VehiculoController.class);
	private VehiculoService servicio;
	
	public VehiculoController(VehiculoService servicio ) {
		this.servicio = servicio;
	}
	
	@PostMapping
	public boolean insertar(@RequestBody Vehiculo vehiculo) {
		return servicio.insertar(vehiculo);
	}
	
	@GetMapping
	public ArrayList<Vehiculo> listar(){
		return servicio.listar();
	}
	
	@GetMapping("/{placa}")
	public Vehiculo buscarPorPlaca(@PathVariable String placa) {
		return servicio.buscarPorPlaca(placa);
	}
	
	@PutMapping("/{placa}")
	public boolean actualizar(@PathVariable String placa,@RequestBody Vehiculo vehiculo) {
		return servicio.actualizar(placa, vehiculo);
	}
	
	@DeleteMapping("/{placa}")
	public boolean eliminar(@PathVariable String placa) {
		return servicio.eliminar(placa);
	}
}
