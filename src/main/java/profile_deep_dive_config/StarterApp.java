package profile_deep_dive_config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.context.WebApplicationContext;

import profile_deep_dive_config.service.GpayPaymentGetway;
import profile_deep_dive_config.service.PaymentGetway;
import profile_deep_dive_config.service.PaymentProcessor;

//import hellospringbootapp.StarterApp;

//import hellospringbootapp.autoconfig.SpringBootCourse;32


@SpringBootApplication
public class StarterApp  {
	
	public static void main(String[] args) {
//SpringApplication springapplication =new SpringApplication(Appconfig.class);
//		
//		ConfigurableApplicationContext container = springapplication.run(args);
//		
		AnnotationConfigApplicationContext container1=new AnnotationConfigApplicationContext ();
		
		container1.getEnvironment().setActiveProfiles("gpay");
		container1.register(Appconfig.class);
		
		container1.refresh();
		
		
		
		container1.getBean(PaymentProcessor.class).doPayment(500);
//		System.out.println("hello");
//		GpayPaymentGetway gpay = container1.getBean(GpayPaymentGetway.class);
       
    }

	
	
}
