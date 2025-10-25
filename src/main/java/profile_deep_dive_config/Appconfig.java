
//package life_cycle_alltogether;
package profile_deep_dive_config;




import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Profile;

import profile_deep_dive_config.service.GpayGetwayConfig;
import profile_deep_dive_config.service.GpayPaymentGetway;
import profile_deep_dive_config.service.PaymentGetway;
import profile_deep_dive_config.service.PaypalPaymentGetway;
import profile_deep_dive_config.service.PaymentProcessor;
import profile_deep_dive_config.service.PaypalGetwayConfig;

@Configuration
//@ComponentScan
@Import({GpayGetwayConfig.class,PaypalGetwayConfig.class})
public class Appconfig{
	
	
	
	@Bean
	public PaymentProcessor PaymentProcessor(PaymentGetway paymentgetway) {
		return new PaymentProcessor(paymentgetway);
	}

	
	
}
