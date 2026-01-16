package project;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxServices;
import model.services.RentalService;

public class Application {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		System.out.println("Entre com os dados do aluguel");

		System.out.print("Modelo do carro: ");
		String model = sc.nextLine();
	
		try {
			System.out.print("Retirada (dd/MM/yyyy): ");
			LocalDateTime start = LocalDateTime.parse(sc.nextLine(), format);
	
			System.out.print("Retorno (dd/MM/yyyy): ");
			LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), format);
	
			CarRental carRental = new CarRental(start, finish, new Vehicle (model));
			
			System.out.print("Entre com o preço por hora: ");
			double pricePerHour = sc.nextDouble();
			
			System.out.print("Entre com o preço por dia: "); 
			double pricePerDay = sc.nextDouble(); 
				
			RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxServices());
		
			rentalService.processInvoice(carRental); 
			
			System.out.println("FATURA: ");
			System.out.println("Pagamento basico: " + String.format("%.2f", carRental.getInvoice().getBasicPayment()));
			System.out.println("Imposto: " + String.format("%.2f", carRental.getInvoice().getTax()));
			System.out.println ("Pagamento total: " + String.format("%.2f", carRental.getInvoice().getTotalPayment()));
			 
			}
		catch(DateTimeParseException e) {
			System.out.println("Error " + e.getMessage());
		}
		
		
		 	
		sc.close();
		
	}
}