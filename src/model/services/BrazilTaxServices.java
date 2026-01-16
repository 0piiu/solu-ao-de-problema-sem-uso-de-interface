package model.services;

public class BrazilTaxServices implements TaxService{

	public Double tax(double amount) { // metodo reponsavel pelo calculo de tax (imposto) 

		if (amount > 100) { 
			return amount * 0.15;
		}
		return amount * 0.2;
	} 
}