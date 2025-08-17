package com.practica.java.obb.practicajava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.practica.java.obb.practicajava.ejercicio.BraceChecker;
import com.practica.java.obb.practicajava.ejercicio.Kata;

@SpringBootApplication
public class PracticajavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(PracticajavaApplication.class, args);
		System.out.println("Hello, World!");

		Kata kata = new Kata();
		String original = "Hello, World!";
		String cifrado = kata.rot13(original);
		System.out.println("Original: " + original);
		System.out.println("Cifrado con ROT13: " + cifrado);	

	}
}