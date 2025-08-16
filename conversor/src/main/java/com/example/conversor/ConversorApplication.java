package com.example.conversor;

import java.util.Map;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ConversorApplication implements CommandLineRunner {

	private static final String API_KEY = "06fc9293e7228882a8900fb5";
	private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

	public static void main(String[] args) {
		SpringApplication.run(ConversorApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {
			System.out.println("\nSea bienvenido/a al Conversor de Moneda =]");
			System.out.println("1) Dólar >> Peso argentino");
			System.out.println("2) Peso argentino >> Dólar");
			System.out.println("3) Dólar >> Real brasileño");
			System.out.println("4) Real brasileño >> Dólar");
			System.out.println("5) Dólar >> Peso colombiano");
			System.out.println("6) Peso colombiano >> Dólar");
			System.out.println("7) Salir");
			System.out.print("Elija una opción válida: ");

			opcion = scanner.nextInt();

			if (opcion >= 1 && opcion <= 6) {
				System.out.print("Ingrese la cantidad: ");
				double cantidad = scanner.nextDouble();

				String from = "", to = "";
				switch (opcion) {
					case 1: from = "USD"; to = "ARS"; break;
					case 2: from = "ARS"; to = "USD"; break;
					case 3: from = "USD"; to = "BRL"; break;
					case 4: from = "BRL"; to = "USD"; break;
					case 5: from = "USD"; to = "COP"; break;
					case 6: from = "COP"; to = "USD"; break;
				}

				double resultado = convertir(from, to, cantidad);
				System.out.println("Resultado: " + resultado + " " + to);
			}

		} while (opcion != 7);

		System.out.println("Gracias por usar el conversor =]");
		scanner.close();
	}

	public static double convertir(String from, String to, double amount) {
		String url = BASE_URL + API_KEY + "/pair/" + from + "/" + to + "/" + amount;

		RestTemplate restTemplate = new RestTemplate();
		Map<String, Object> response = restTemplate.getForObject(url, Map.class);

		if (response != null && response.containsKey("conversion_result")) {
			return ((Number) response.get("conversion_result")).doubleValue();
		} else {
			throw new RuntimeException("Error obteniendo datos de la API");
		}
	}
}
