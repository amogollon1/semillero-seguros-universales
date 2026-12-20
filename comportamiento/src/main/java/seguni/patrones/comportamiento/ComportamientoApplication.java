package seguni.patrones.comportamiento;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import state.ControlRemotoService;
import strategy.PagoService;
import templatemethod.CafeteriaService;
import visitor.MensajeriaService;

@SpringBootApplication(scanBasePackages = {"seguni.patrones.comportamiento", "state", "strategy", "templatemethod", "visitor"})
public class ComportamientoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComportamientoApplication.class, args);
	}
	/*
	@Bean
    CommandLineRunner ejecutarState(ControlRemotoService control) {
        return args -> control.probarDron();
    }
	
	@Bean
	CommandLineRunner ejecutarStrategy(PagoService pagoService) {
		return args -> {
			pagoService.pagar("TARJETA", 100.0);
	        pagoService.pagar("TRANSFERENCIA", 250.0);
	        pagoService.pagar("EFECTIVO", 50.0);
		};
	}
	
	@Bean
    CommandLineRunner ejecutarTemplateMethod(CafeteriaService cafeteria) {
        return args -> cafeteria.probarBebidas();
    }
	*/
	@Bean
	CommandLineRunner ejecutarVisitor(MensajeriaService mensajeria) {
		return args -> mensajeria.enviarPromociones();
	}
}