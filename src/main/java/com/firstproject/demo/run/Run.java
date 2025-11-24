package com.firstproject.demo.run;
import java.time.LocalDateTime;

import jakarta.persistence.Version;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "run")
public record Run(
    @Id
    Integer id,

    @NotEmpty
    @Column(nullable = false)
    String title,

    @Column(name = "started_on", nullable = false)
    LocalDateTime startedOn,

    @Column(name = "ended_on", nullable = false)
    LocalDateTime endedOn,
    
    @Positive
    @Column(nullable = false)
    Integer miles,

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    Location location
    // @Version
    // Integer version
) {


    public Run(Integer id, String title, LocalDateTime startedOn, LocalDateTime endedOn, Integer miles, Location location) {
        this.id = id != null ? id : null;
        this.title = title;
        this.startedOn = startedOn;
        this.endedOn = endedOn;
        this.miles = miles;
        this.location = location;
        // this.version = version;

        if (startedOn.isAfter(endedOn)) {
            throw new IllegalArgumentException("startedOn must be before endedOn");
        }
    }
}
