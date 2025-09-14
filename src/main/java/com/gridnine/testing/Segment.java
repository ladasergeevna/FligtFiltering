package com.gridnine.testing;

import com.gridnine.testing.Flight;
import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "segments")
class Segment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime departureDate;
    private LocalDateTime arrivalDate;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;

    public Segment() {
    }

   /* public Segment(LocalDateTime departureDate, LocalDateTime arrivalDate) {
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
    }*/
   public Segment(final LocalDateTime dep, final LocalDateTime arr) {
        departureDate = Objects.requireNonNull(dep);
        arrivalDate = Objects.requireNonNull(arr);
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public LocalDateTime getArrivalDate() {
        return arrivalDate;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    @Override
    public String toString() {
        return "Segment{" +
                "dep=" + departureDate +
                ", arr=" + arrivalDate +
                '}';
    }
}