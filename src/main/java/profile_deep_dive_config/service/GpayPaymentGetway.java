package profile_deep_dive_config.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;




public class GpayPaymentGetway implements PaymentGetway {

	
	public void pay(int amount){
		System.out.println("paying through google pay");
		System.out.println("payment processing for amount "+ amount);
		
		
	}
	
	

}
