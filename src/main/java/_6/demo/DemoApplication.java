package _6.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;

import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/marcas")
public class DemoApplication {

	private RestClient cliente = RestClient.create("https://parallelum.com.br/fipe/api/v1/carros");

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping
	public List<Marca> buscaTodasMarcas() {
		return cliente.get()
				.uri("/marcas")
				.retrieve()
				.body(new ParameterizedTypeReference<List<Marca>>() {});
	}
}
