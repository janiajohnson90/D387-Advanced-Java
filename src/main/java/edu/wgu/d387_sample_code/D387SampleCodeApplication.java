package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.translations.WelcomeMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

import static java.lang.System.getProperty;

@SpringBootApplication
public class D387SampleCodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(D387SampleCodeApplication.class, args);

		//English message
		WelcomeMessage WelcomeMessageEnglish = new WelcomeMessage(Locale.US);
		Thread englishMessage = new Thread(WelcomeMessageEnglish);
		englishMessage.start();

		//French message
		WelcomeMessage WelcomeMessageFrench = new WelcomeMessage((Locale.CANADA_FRENCH));
		Thread frenchMessage = new Thread(WelcomeMessageFrench);
		frenchMessage.start();
    }

}
