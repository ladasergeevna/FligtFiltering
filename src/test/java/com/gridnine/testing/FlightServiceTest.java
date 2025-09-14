package com.gridnine.testing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Тест для метода saveAll
    @Test
    void saveAllShouldCallRepositorySaveAll() {
        List<Flight> flights = Arrays.asList(new Flight(), new Flight());

        flightService.saveAll(flights);

        verify(flightRepository, times(1)).saveAll(flights);
    }

    // Тест для метода findFlightsNoPastDeparture
    @Test
    void findFlightsNoPastDepartureShouldReturnFlightsFromRepository() {
        List<Flight> expectedFlights = Arrays.asList(new Flight(), new Flight());
        when(flightRepository.findFlightsNoPastDeparture()).thenReturn(expectedFlights);

        List<Flight> actualFlights = flightService.findFlightsNoPastDeparture();

        assertEquals(expectedFlights, actualFlights);
        verify(flightRepository, times(1)).findFlightsNoPastDeparture();
    }

    // Тест для метода findFlightsValidSegmentTimes
    @Test
    void findFlightsValidSegmentTimesShouldReturnFlightsFromRepository() {
        List<Flight> expectedFlights = Arrays.asList(new Flight(), new Flight());
        when(flightRepository.findFlightsValidSegmentTimes()).thenReturn(expectedFlights);

        List<Flight> actualFlights = flightService.findFlightsValidSegmentTimes();

        assertEquals(expectedFlights, actualFlights);
        verify(flightRepository, times(1)).findFlightsValidSegmentTimes();
    }

    // Тест для метода findFlightsMaxGroundTime
    @Test
    void findFlightsMaxGroundTimeShouldReturnFlightsFromRepository() {
        List<Flight> expectedFlights = Arrays.asList(new Flight(), new Flight());
        when(flightRepository.findFlightsMaxGroundTime()).thenReturn(expectedFlights);

        List<Flight> actualFlights = flightService.findFlightsMaxGroundTime();

        assertEquals(expectedFlights, actualFlights);
        verify(flightRepository, times(1)).findFlightsMaxGroundTime();
    }
}