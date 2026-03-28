package br.com.tiagoolileite.fipestreams;

import br.com.tiagoolileite.fipestreams.main.FipeStreamsMain;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FipeStreamsApplication implements CommandLineRunner {

	private final FipeStreamsMain mainFipe;

	public FipeStreamsApplication(FipeStreamsMain mainFipe) {
		this.mainFipe = mainFipe;
	}

	public static void main(String[] args) {
		SpringApplication.run(FipeStreamsApplication.class, args);
	}

	@Override
	public void run(String @NonNull ... args) throws Exception {
		mainFipe.iniciar();
	}
}
