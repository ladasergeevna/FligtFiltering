package com.gridnine.testing;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    /**
     * Запрос для набора данных: Нет вылетов до текущего момента времени
     *
     * возвращает список рейсов с корректным временем вылета
     */
    @Query(nativeQuery = true, value = """
        SELECT DISTINCT f.*
        FROM flights f
        WHERE NOT EXISTS (
          SELECT 1 FROM segments s WHERE s.flight_id = f.id AND s.departure_date < CURRENT_TIMESTAMP
        )
        """)
    List<Flight> findFlightsNoPastDeparture();

    /**
     * Запрос для набора данных: Нет сегментов с прилётом раньше вылета
     *
     * возвращает список рейсов с валидными временными интервалами в сегментах
     */

    @Query(nativeQuery = true, value = """
        SELECT DISTINCT f.*
        FROM flights f
        WHERE NOT EXISTS (
          SELECT 1 FROM segments s WHERE s.flight_id = f.id AND s.arrival_date < s.departure_date
        )
        """)
    List<Flight> findFlightsValidSegmentTimes();

    /**
     * Запрос для набора данных: Общее время на земле ≤ 2 часа (7200 секунд), либо прямые корректные перелеты
     *
     * возвращает список рейсов с максимально допустимым временем нахождения на земле либо прямые корректные перелеты
     */
    @Query(nativeQuery = true, value = """
    SELECT DISTINCT f.*
    FROM flights f
    JOIN (
        SELECT s1.flight_id,
               SUM(DATEDIFF('SECOND', s1.arrival_date, s2.departure_date)) AS total_ground_seconds
        FROM segments s1
        LEFT JOIN segments s2
          ON s1.flight_id = s2.flight_id
         AND s2.departure_date > s1.arrival_date
         AND NOT EXISTS (
            SELECT 1 FROM segments s3
            WHERE s3.flight_id = s1.flight_id
              AND s3.departure_date > s1.arrival_date
              AND s3.departure_date < s2.departure_date
        )
        GROUP BY s1.flight_id
    ) gt ON gt.flight_id = f.id
    WHERE COALESCE(gt.total_ground_seconds, 0) <= 7200
    """)
    List<Flight> findFlightsMaxGroundTime();
}
