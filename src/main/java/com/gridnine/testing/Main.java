package com.gridnine.testing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
@SpringBootApplication(scanBasePackages = "com.gridnine.testing")
public class Main {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(Main.class, args);

        FlightService flightService = ctx.getBean(FlightService.class);

        List<Flight> testFlights = FlightBuilder.createFlights();

        flightService.saveAll(testFlights);

        // Выводим перелёты, у кого нет вылетов в прошлом
        System.out.println("Flights with no past departure:");
        flightService.findFlightsNoPastDeparture().forEach(flight -> System.out.println(flight));

        // Выводим перелёты, у которых нет сегментов с прилётом раньше вылета
        System.out.println("\nFlights with valid segment times:");
        flightService.findFlightsValidSegmentTimes().forEach(flight -> System.out.println(flight));

        // Выводим перелёты, у которых время на земле ≤ 2 часа
        System.out.println("\nFlights with max ground time ≤ 2 hours:");
        flightService.findFlightsMaxGroundTime().forEach(flight -> System.out.println(flight));
    }
}