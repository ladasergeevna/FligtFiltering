package com.gridnine.testing;

import com.gridnine.testing.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    /**
     * Метод для сохранения списка рейсов в репозитории.
     *
     * @param flights список рейсов для сохранения
     */
    public void saveAll(List<Flight> flights) {
        flightRepository.saveAll(flights);
    }

    /**
     * Метод для получения списка рейсов, у которых время вылета не в прошлом.
     *
     * @return список рейсов с будущим или текущим временем вылета
     */
    public List<Flight> findFlightsNoPastDeparture() {
        return flightRepository.findFlightsNoPastDeparture();
    }

    /**
     * Метод для получения списка рейсов, сегменты которых имеют правильные временные параметры:
     * время вылета сегмента всегда раньше времени прилёта.
     *
     * @return список рейсов с валидными временными интервалами в сегментах
     */
    public List<Flight> findFlightsValidSegmentTimes() {
        return flightRepository.findFlightsValidSegmentTimes();
    }

    /**
     * Метод для получения списка рейсов, у которых суммарное время пребывания на земле
     * между сегментами не превышает 2 часа.
     *
     * @return список рейсов с максимально допустимым временем нахождения на земле
     */
    public List<Flight> findFlightsMaxGroundTime() {
        return flightRepository.findFlightsMaxGroundTime();
    }
}