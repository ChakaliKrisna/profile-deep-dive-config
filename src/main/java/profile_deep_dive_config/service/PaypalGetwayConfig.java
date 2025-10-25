package profile_deep_dive_config.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("paypal")
public class PaypalGetwayConfig {
	
	
	@Bean
	
	public PaypalPaymentGetway payplpayment() {
		return new PaypalPaymentGetway();
	}

}
