package profile_deep_dive_config.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("gpay")
public class GpayGetwayConfig {
	
	
	@Bean
	public GpayPaymentGetway gpaypayment() {
		return new GpayPaymentGetway();
	}


}
