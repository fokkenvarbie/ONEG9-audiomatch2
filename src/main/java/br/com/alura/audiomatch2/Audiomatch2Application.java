package br.com.alura.audiomatch2;

import br.com.alura.audiomatch2.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Audiomatch2Application implements CommandLineRunner {

    private final Principal principal;

    public Audiomatch2Application(Principal principal) {
        this.principal = principal;
    }

    public static void main(String[] args) {
        SpringApplication.run(Audiomatch2Application.class, args);
    }

    @Override
    public void run(String... args) {
        principal.exibeMenu();
    }
}