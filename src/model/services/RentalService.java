package model.services;

import java.time.Duration;

import model.entities.CarRental;
import model.entities.Invoice;

public class RentalService {
	
	private double pricePerHour;
	private double pricePerDay;
	
	private BrazilTaxServices taxService;
	

	public RentalService(double pricePerHour, double pricePerDay, BrazilTaxServices taxService) { //nao foi criado o construtor sem argumentos para obrigar a inserir os argumentos
		this.pricePerHour = pricePerHour;
		this.pricePerDay = pricePerDay;
		this.taxService = taxService;
	}

	public void processInvoice(CarRental carRental) {
		double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
		final double HOURS = minutes / 60;
		
		double basicPayment;	
		if (HOURS <= 12) {
			basicPayment = pricePerHour * Math.ceil(HOURS); // fazendo a conversao para dias 	
		}
		else {
			basicPayment = pricePerDay * Math.ceil(HOURS/24); // arredondando o valor para cima, com o ceil
		}
		
		double tax = taxService.tax(basicPayment);
		carRental.setInvoice(new Invoice(basicPayment, tax));
	}
	 
}
 