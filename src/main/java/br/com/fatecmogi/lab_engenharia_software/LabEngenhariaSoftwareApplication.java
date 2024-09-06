package br.com.fatecmogi.lab_engenharia_software;

import br.com.fatecmogi.lab_engenharia_software.model.database.PostgresConnection;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LabEngenhariaSoftwareApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabEngenhariaSoftwareApplication.class, args);
		PostgresConnection.testConnection();
	}

}
