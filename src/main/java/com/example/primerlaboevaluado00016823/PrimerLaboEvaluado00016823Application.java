package com.example.primerlaboevaluado00016823;

import com.example.primerlaboevaluado00016823.common.BowPrinter;
import com.example.primerlaboevaluado00016823.services.BOWservice;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PrimerLaboEvaluado00016823Application {

    public static void main(String[] args) {
        SpringApplication.run(PrimerLaboEvaluado00016823Application.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(BOWservice service, BowPrinter printer) {

        return args -> {
            System.out.println("<MOSTRANDO POR BASE VIRUS = T-Virus>");
            printer.printBOWS(
                    service.getBOWSByBaseVirus("T-Virus")
            );
            System.out.println("<MOSTRANDO POR BASE VIRUS = Cadou>");
            printer.printBOWS(
                    service.getBOWSByBaseVirus("Cadou")
            );
            System.out.println("<MOSTRANDO VIRUS BASE LIBRES>");
            printer.printViruses(
                    service.getFreeUniqueViruses()
            );
            System.out.println("<MOSTRANDO ESPECIMENES LIBRES>");
            printer.printBOWS(
                    service.getBOWSByCurrentState("En libertad")
            );
        };
    }

}
