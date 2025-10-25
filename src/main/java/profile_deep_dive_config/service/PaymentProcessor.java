package profile_deep_dive_config.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


public class PaymentProcessor{
	
	
 private PaymentGetway paymentgetway;



 public PaymentProcessor(PaymentGetway paymentgetway) {
		
		this.paymentgetway = paymentgetway;
	}



	public void doPayment(int amount ) {
		
		
		paymentgetway.pay(amount);
	}
	

}
