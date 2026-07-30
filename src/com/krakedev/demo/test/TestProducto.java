package com.krakedev.demo.test;

import com.krakedev.demo.Producto;

public class TestProducto {

	public static void main(String[] args) {
		
		// Instanciar Producto/Constructor definido
		Producto producto = new Producto(101, "Laptop");
		
		// Asignar valores
		producto.setDescripcion("Gamer 16GB RAM");
		producto.setPeso(3.5);
		
		// Imprimir
		System.out.println("*****VALORES IMPRESOS*****");
		System.out.println("Codigo: "+producto.getCodigo());
		System.out.println("Nombre: "+producto.getNombre());
		System.out.println("Descripcion: "+producto.getDescripcion());
		System.out.println("Peso: "+producto.getPeso());

	}

}
