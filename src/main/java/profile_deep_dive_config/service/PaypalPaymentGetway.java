package profile_deep_dive_config.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;



public class PaypalPaymentGetway  implements PaymentGetway{
	

	@Override
	public void pay(int amount){
		System.out.println("paying through paypal");
		System.out.println("payment processing for amount "+ amount);
		
		
	}
	
	
	

}
