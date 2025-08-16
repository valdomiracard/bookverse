package com.alura.bookverse;

import com.alura.bookverse.cli.MenuCLI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookverseApplication implements CommandLineRunner {

		private final MenuCLI menuCLI;


    public BookverseApplication(MenuCLI menuCLI) {
		this.menuCLI = menuCLI;

	}

	public static void main(String[] args) {
		SpringApplication.run(BookverseApplication.class, args);

	}

			@Override
			public void run(String... args) {

				menuCLI.start();
	}

}
