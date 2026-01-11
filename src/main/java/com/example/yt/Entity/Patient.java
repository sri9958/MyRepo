package com.example.yt.Entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Nonnull
    private String name;

    @NotNull
    @Column(unique = true)
    private String email;

    @NonNull
    private String address;

    @Nonnull
    private LocalDate dateOfBirth;

    @Nonnull
    private  LocalDate registerDate;
}
