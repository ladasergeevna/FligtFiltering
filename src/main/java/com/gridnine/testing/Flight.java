package com.gridnine.testing;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity для полетов.
 *
 * @author Lada Kozlova, 2025
 * @version 0.0.1
 */

@Entity
@Table(name = "flights")
class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private final List<Segment> segments;

    Flight(final List<Segment> segs) {
        segments = segs;
        for (Segment segment : segments) {
            segment.setFlight(this);
        }
    }

    Flight() {
        segments = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public List<Segment> getSegments() {
        return segments;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "id=" + id +
                ", segments=" + segments +
                '}';
    }
}